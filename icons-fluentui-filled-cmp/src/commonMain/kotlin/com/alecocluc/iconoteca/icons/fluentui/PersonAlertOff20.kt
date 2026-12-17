package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonAlertOff20: ImageVector
    get() {
        if (_PersonAlertOff20 != null) {
            return _PersonAlertOff20!!
        }
        _PersonAlertOff20 = ImageVector.Builder(
            name = "PersonAlertOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-5f, 9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(0.64f, 0f, 1.26f, -0.05f, 1.86f, -0.14f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.33f, -2.5f)
                lineToRelative(0.97f, -0.82f)
                verticalLineTo(13f)
                curveToRelative(0f, -0.12f, 0f, -0.24f, 0.02f, -0.36f)
                lineToRelative(-0.58f, -0.58f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10.5f, 11f)
                horizontalLineTo(4f)
                close()
                moveToRelative(14.65f, 7.35f)
                lineTo(17.29f, 17f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, -0.88f)
                lineTo(12.5f, 15f)
                verticalLineToRelative(-2f)
                arcToRelative(3f, 3f, 0f, false, true, 0.08f, -0.7f)
                lineToRelative(-0.93f, -0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(7f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                close()
                moveToRelative(-0.15f, -2.97f)
                lineToRelative(-4.79f, -4.79f)
                arcTo(3f, 3f, 0f, false, true, 18.5f, 13f)
                verticalLineToRelative(2.38f)
                close()
                moveToRelative(-3f, 3.62f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineToRelative(2.83f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                close()
            }
        }.build()
        return _PersonAlertOff20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAlertOff20: ImageVector? = null
