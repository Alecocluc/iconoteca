package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonPasskey20: ImageVector
    get() {
        if (_PersonPasskey20 != null) {
            return _PersonPasskey20!!
        }
        _PersonPasskey20 = ImageVector.Builder(
            name = "PersonPasskey20",
            defaultWidth = 20.dp,
            defaultHeight = 21.dp,
            viewportWidth = 20f,
            viewportHeight = 21f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-5f, 9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 10f, 18f)
                arcToRelative(9.14f, 9.14f, 0f, false, false, 5.14f, -1.4f)
                verticalLineToRelative(-2.22f)
                curveToRelative(-1.19f, -0.65f, -2f, -1.92f, -2f, -3.38f)
                horizontalLineTo(5.01f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, 2f, 2.83f)
                verticalLineToRelative(5.03f)
                curveToRelative(0f, 0.1f, 0.03f, 0.2f, 0.1f, 0.27f)
                lineToRelative(0.6f, 0.73f)
                curveToRelative(0.16f, 0.2f, 0.46f, 0.2f, 0.63f, 0.03f)
                lineToRelative(1.54f, -1.57f)
                arcToRelative(0.43f, 0.43f, 0f, false, false, -0.02f, -0.62f)
                lineToRelative(-1.35f, -1.2f)
                lineToRelative(1.35f, -1.18f)
                curveToRelative(0.2f, -0.17f, 0.2f, -0.47f, 0f, -0.64f)
                lineToRelative(-0.94f, -0.82f)
                arcTo(3f, 3f, 0f, true, false, 14f, 11f)
                close()
                moveToRelative(4f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _PersonPasskey20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPasskey20: ImageVector? = null
