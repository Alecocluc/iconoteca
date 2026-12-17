package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonAlertOff24: ImageVector
    get() {
        if (_PersonAlertOff24 != null) {
            return _PersonAlertOff24!!
        }
        _PersonAlertOff24 = ImageVector.Builder(
            name = "PersonAlertOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 22f)
                curveToRelative(-0.22f, 0.58f, -0.8f, 1f, -1.5f, 1f)
                curveToRelative(-0.69f, 0f, -1.28f, -0.42f, -1.5f, -1f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-6.28f, -9.28f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(8.5f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(19.94f, 21f)
                horizontalLineToRelative(-6.95f)
                curveToRelative(-0.4f, 0f, -0.6f, 0f, -0.7f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.24f, -0.66f)
                curveToRelative(0.04f, -0.1f, 0.2f, -0.23f, 0.5f, -0.49f)
                lineToRelative(0.95f, -0.8f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.43f, 0.07f, -0.85f, 0.2f, -1.24f)
                lineToRelative(-0.98f, -0.98f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(11.67f, 14f)
                curveToRelative(0.08f, 0.18f, 0.2f, 0.34f, 0.34f, 0.49f)
                lineToRelative(0.58f, 0.57f)
                arcToRelative(4.99f, 4.99f, 0f, false, false, -0.05f, 0.3f)
                lineToRelative(-0.01f, 0.14f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.53f, 0.2f, 1.05f, 0.54f, 1.46f)
                curveTo(5.3f, 19.75f, 7.26f, 20.5f, 10f, 20.5f)
                curveToRelative(0.34f, 0f, 0.68f, -0.01f, 1f, -0.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.9f, 1.4f)
                curveToRelative(-0.6f, 0.09f, -1.23f, 0.13f, -1.9f, 0.13f)
                curveToRelative(-3.15f, 0f, -5.53f, -0.9f, -7.1f, -2.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.9f, -2.43f)
                verticalLineToRelative(-0.58f)
                curveTo(2f, 15f, 3.01f, 14f, 4.25f, 14f)
                horizontalLineToRelative(7.42f)
                close()
                moveToRelative(5.83f, -2f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(19.03f)
                lineToRelative(-6.3f, -6.3f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, 2.3f, -0.73f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _PersonAlertOff24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAlertOff24: ImageVector? = null
