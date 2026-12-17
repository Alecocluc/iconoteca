package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonAlertOff32: ImageVector
    get() {
        if (_PersonAlertOff32 != null) {
            return _PersonAlertOff32!!
        }
        _PersonAlertOff32 = ImageVector.Builder(
            name = "PersonAlertOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 9f)
                arcTo(7f, 7f, 0f, true, true, 7f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcTo(5f, 5f, 0f, true, false, 9f, 9f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(5.5f, 18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 14f, 30f)
                curveToRelative(2.11f, 0f, 4.11f, -0.36f, 5.85f, -1f)
                horizontalLineTo(17.1f)
                arcToRelative(2.22f, 2.22f, 0f, false, true, -1.76f, -1.05f)
                curveToRelative(-0.44f, 0.03f, -0.88f, 0.05f, -1.34f, 0.05f)
                curveToRelative(-2.88f, 0f, -5.43f, -0.74f, -7.24f, -1.9f)
                curveTo(4.94f, 24.96f, 4f, 23.48f, 4f, 22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(11.46f)
                lineToRelative(-0.73f, -0.73f)
                curveToRelative(-0.36f, -0.36f, -0.59f, -0.8f, -0.68f, -1.27f)
                horizontalLineTo(5.5f)
                close()
                moveToRelative(23.8f, 12.2f)
                lineToRelative(-2.71f, -2.7f)
                horizontalLineTo(17.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.5f, -1.25f)
                lineToRelative(2.3f, -2.6f)
                verticalLineTo(21f)
                curveToRelative(0f, -0.34f, 0.03f, -0.67f, 0.1f, -0.99f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.42f)
                lineToRelative(12f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.42f)
                close()
                moveTo(21.01f, 17f)
                lineTo(29f, 24.97f)
                verticalLineTo(21f)
                arcToRelative(5f, 5f, 0f, false, false, -7.98f, -4.01f)
                close()
                moveTo(24f, 31f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -2.24f, -2f)
                horizontalLineToRelative(4.49f)
                arcTo(2.2f, 2.2f, 0f, false, true, 24f, 31f)
                close()
            }
        }.build()
        return _PersonAlertOff32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAlertOff32: ImageVector? = null
