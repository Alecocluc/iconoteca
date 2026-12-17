package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonAlertOff24: ImageVector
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
                arcToRelative(5f, 5f, 0f, false, false, -0.06f, 0.44f)
                verticalLineToRelative(0.06f)
                arcToRelative(5f, 5f, 0f, false, false, -0.02f, 0.18f)
                verticalLineToRelative(2.8f)
                lineToRelative(-0.62f, 0.51f)
                lineToRelative(-0.37f, 0.33f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.39f, 2.5f)
                curveToRelative(-0.6f, 0.08f, -1.24f, 0.12f, -1.91f, 0.12f)
                curveToRelative(-3.42f, 0f, -5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15f, 3f, 14f, 4.24f, 14f)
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
            }
        }.build()
        return _PersonAlertOff24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAlertOff24: ImageVector? = null
