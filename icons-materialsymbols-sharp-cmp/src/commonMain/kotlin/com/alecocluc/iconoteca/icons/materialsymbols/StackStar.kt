package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.StackStar: ImageVector
    get() {
        if (_StackStar != null) {
            return _StackStar!!
        }
        _StackStar = ImageVector.Builder(
            name = "StackStar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(516f, 717f)
                lineTo(600f, 667f)
                lineTo(684f, 717f)
                lineTo(662f, 622f)
                lineTo(735f, 558f)
                lineTo(638f, 550f)
                lineTo(600f, 460f)
                lineTo(562f, 550f)
                lineTo(465f, 558f)
                lineTo(538f, 622f)
                lineTo(516f, 717f)
                close()
                moveTo(260f, 580f)
                lineTo(260f, 640f)
                lineTo(80f, 640f)
                lineTo(80f, 80f)
                lineTo(640f, 80f)
                lineTo(640f, 260f)
                lineTo(580f, 260f)
                lineTo(580f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 580f)
                lineTo(260f, 580f)
                close()
                moveTo(320f, 880f)
                lineTo(320f, 320f)
                lineTo(880f, 320f)
                lineTo(880f, 880f)
                lineTo(320f, 880f)
                close()
                moveTo(380f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 380f)
                lineTo(380f, 380f)
                lineTo(380f, 820f)
                close()
                moveTo(600f, 600f)
                close()
            }
        }.build()
        return _StackStar!!
    }

@Suppress("ObjectPropertyName")
private var _StackStar: ImageVector? = null
