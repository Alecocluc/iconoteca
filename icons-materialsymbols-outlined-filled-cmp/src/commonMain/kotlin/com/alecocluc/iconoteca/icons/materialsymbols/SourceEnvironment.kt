package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SourceEnvironment: ImageVector
    get() {
        if (_SourceEnvironment != null) {
            return _SourceEnvironment!!
        }
        _SourceEnvironment = ImageVector.Builder(
            name = "SourceEnvironment",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 170f)
                lineTo(275f, 40f)
                lineTo(470f, 170f)
                lineTo(470f, 285f)
                lineTo(880f, 285f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(245f, 780f)
                lineTo(245f, 675f)
                lineTo(140f, 675f)
                lineTo(140f, 780f)
                close()
                moveTo(140f, 615f)
                lineTo(245f, 615f)
                lineTo(245f, 510f)
                lineTo(140f, 510f)
                lineTo(140f, 615f)
                close()
                moveTo(140f, 450f)
                lineTo(245f, 450f)
                lineTo(245f, 345f)
                lineTo(140f, 345f)
                lineTo(140f, 450f)
                close()
                moveTo(140f, 285f)
                lineTo(245f, 285f)
                lineTo(245f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 285f)
                close()
                moveTo(305f, 285f)
                lineTo(410f, 285f)
                lineTo(410f, 180f)
                lineTo(305f, 180f)
                lineTo(305f, 285f)
                close()
                moveTo(305f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 345f)
                lineTo(305f, 345f)
                lineTo(305f, 780f)
                close()
                moveTo(550f, 510f)
                lineTo(550f, 450f)
                lineTo(715f, 450f)
                lineTo(715f, 510f)
                lineTo(550f, 510f)
                close()
                moveTo(550f, 675f)
                lineTo(550f, 615f)
                lineTo(715f, 615f)
                lineTo(715f, 675f)
                lineTo(550f, 675f)
                close()
                moveTo(410f, 510f)
                lineTo(410f, 450f)
                lineTo(470f, 450f)
                lineTo(470f, 510f)
                lineTo(410f, 510f)
                close()
                moveTo(410f, 675f)
                lineTo(410f, 615f)
                lineTo(470f, 615f)
                lineTo(470f, 675f)
                lineTo(410f, 675f)
                close()
            }
        }.build()
        return _SourceEnvironment!!
    }

@Suppress("ObjectPropertyName")
private var _SourceEnvironment: ImageVector? = null
