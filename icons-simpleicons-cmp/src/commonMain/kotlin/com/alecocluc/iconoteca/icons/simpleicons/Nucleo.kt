package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nucleo: ImageVector
    get() {
        if (_Nucleo != null) {
            return _Nucleo!!
        }
        _Nucleo = ImageVector.Builder(
            name = "Nucleo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.025f, 0f)
                arcToRelative(3.868f, 3.868f, 0f, false, false, -1.964f, 0.525f)
                lineTo(1.354f, 5.55f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(15.853f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, 3.463f, -2.115f)
                lineTo(13.922f, 0.508f)
                arcTo(3.868f, 3.868f, 0f, false, false, 12.025f, 0f)
                close()
                moveToRelative(9.81f, 5.072f)
                lineTo(13.91f, 18.801f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, 0.1f, 4.056f)
                lineToRelative(6.734f, -3.908f)
                arcToRelative(3.865f, 3.865f, 0f, false, false, 1.914f, -3.35f)
                verticalLineTo(5.55f)
                lineToRelative(-0.822f, -0.477f)
                close()
                moveTo(1.46f, 7.848f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, -0.117f, 0.004f)
                lineToRelative(0.017f, 7.787f)
                arcToRelative(3.868f, 3.868f, 0f, false, false, 1.946f, 3.334f)
                lineTo(12.008f, 24f)
                lineToRelative(0.824f, -0.475f)
                lineToRelative(-7.926f, -13.73f)
                arcTo(3.9f, 3.9f, 0f, false, false, 1.46f, 7.848f)
                close()
                moveTo(11.992f, 9.1f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, -2.584f, 2.6f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, 2.6f, 2.599f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, 2.6f, -2.6f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, -2.6f, -2.6f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, -0.016f, 0f)
                close()
            }
        }.build()
        return _Nucleo!!
    }

@Suppress("ObjectPropertyName")
private var _Nucleo: ImageVector? = null
