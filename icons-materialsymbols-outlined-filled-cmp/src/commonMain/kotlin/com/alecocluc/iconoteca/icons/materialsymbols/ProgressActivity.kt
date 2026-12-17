package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ProgressActivity: ImageVector
    get() {
        if (_ProgressActivity != null) {
            return _ProgressActivity!!
        }
        _ProgressActivity = ImageVector.Builder(
            name = "ProgressActivity",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(323f, 849f)
                quadTo(250f, 818f, 196f, 764f)
                quadTo(142f, 710f, 111f, 637f)
                quadTo(80f, 564f, 80f, 480f)
                quadTo(80f, 396f, 111f, 323f)
                quadTo(142f, 250f, 196f, 196f)
                quadTo(250f, 142f, 323f, 111f)
                quadTo(396f, 80f, 480f, 80f)
                quadTo(492f, 80f, 501f, 89f)
                quadTo(510f, 98f, 510f, 110f)
                quadTo(510f, 122f, 501f, 131f)
                quadTo(492f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239.5f)
                quadTo(140f, 339f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                quadTo(621f, 820f, 720.5f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 468f, 829f, 459f)
                quadTo(838f, 450f, 850f, 450f)
                quadTo(862f, 450f, 871f, 459f)
                quadTo(880f, 468f, 880f, 480f)
                quadTo(880f, 564f, 849f, 637f)
                quadTo(818f, 710f, 764f, 764f)
                quadTo(710f, 818f, 637f, 849f)
                quadTo(564f, 880f, 480f, 880f)
                quadTo(396f, 880f, 323f, 849f)
                close()
            }
        }.build()
        return _ProgressActivity!!
    }

@Suppress("ObjectPropertyName")
private var _ProgressActivity: ImageVector? = null
