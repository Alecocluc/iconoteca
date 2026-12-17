package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonAlertOff16: ImageVector
    get() {
        if (_PersonAlertOff16 != null) {
            return _PersonAlertOff16!!
        }
        _PersonAlertOff16 = ImageVector.Builder(
            name = "PersonAlertOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 14f)
                horizontalLineToRelative(0.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6f)
                curveToRelative(-2.57f, 0f, -4f, -1.56f, -4f, -3f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.38f, -1f)
                horizontalLineToRelative(-4f)
                curveTo(1.67f, 8f, 1f, 8.67f, 1f, 9.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, 1.86f, 4f, 5f, 4f)
                close()
                moveToRelative(1.26f, -7.3f)
                lineToRelative(0.07f, -0.04f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -0.07f, 0.04f)
                close()
                moveTo(6f, 2.5f)
                arcTo(1.75f, 1.75f, 0f, true, true, 6f, 6f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -3.5f)
                close()
                moveToRelative(8.65f, 12.85f)
                lineTo(13.29f, 14f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, -0.88f)
                lineTo(8.5f, 12f)
                verticalLineToRelative(-2f)
                arcToRelative(3f, 3f, 0f, false, true, 0.08f, -0.7f)
                lineToRelative(-0.93f, -0.95f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(7f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                close()
                moveToRelative(-0.15f, -2.97f)
                lineTo(9.7f, 7.59f)
                arcTo(3f, 3f, 0f, false, true, 14.5f, 10f)
                verticalLineToRelative(2.38f)
                close()
                moveToRelative(-3f, 3.62f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineToRelative(2.83f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                close()
            }
        }.build()
        return _PersonAlertOff16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAlertOff16: ImageVector? = null
