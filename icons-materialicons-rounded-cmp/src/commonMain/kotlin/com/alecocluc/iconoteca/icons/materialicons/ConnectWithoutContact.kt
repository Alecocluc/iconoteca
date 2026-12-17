package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ConnectWithoutContact: ImageVector
    get() {
        if (_ConnectWithoutContact != null) {
            return _ConnectWithoutContact!!
        }
        _ConnectWithoutContact = ImageVector.Builder(
            name = "ConnectWithoutContact",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 4f)
                curveToRelative(0f, -1.11f, -0.89f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.89f, -2f, 2f)
                reflectiveCurveToRelative(0.89f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.89f, 2f, -2f)
                close()
                moveToRelative(3.19f, 0.5f)
                curveToRelative(-0.41f, 0f, -0.76f, 0.25f, -0.92f, 0.63f)
                arcTo(2.973f, 2.973f, 0f, false, true, 6.5f, 7f)
                horizontalLineToRelative(-3f)
                curveTo(2.67f, 7f, 2f, 7.67f, 2f, 8.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(6f)
                verticalLineTo(8.74f)
                arcToRelative(4.955f, 4.955f, 0f, false, false, 3.12f, -2.91f)
                curveToRelative(0.26f, -0.64f, -0.24f, -1.33f, -0.93f, -1.33f)
                close()
                moveTo(19f, 17f)
                curveToRelative(1.11f, 0f, 2f, -0.89f, 2f, -2f)
                reflectiveCurveToRelative(-0.89f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.89f, -2f, 2f)
                reflectiveCurveToRelative(0.89f, 2f, 2f, 2f)
                close()
                moveToRelative(1.5f, 1f)
                horizontalLineToRelative(-3f)
                curveToRelative(-1.26f, 0f, -2.33f, -0.77f, -2.77f, -1.87f)
                arcToRelative(0.986f, 0.986f, 0f, false, false, -0.92f, -0.63f)
                curveToRelative(-0.69f, 0f, -1.19f, 0.69f, -0.94f, 1.33f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, 3.12f, 2.91f)
                verticalLineTo(22f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0.01f, -0.83f, -0.66f, -1.5f, -1.49f, -1.5f)
                close()
                moveToRelative(-3.25f, -6.91f)
                reflectiveCurveToRelative(0f, -0.01f, 0.01f, 0f)
                arcToRelative(3.02f, 3.02f, 0f, false, false, -2.17f, 2.17f)
                verticalLineToRelative(-0.01f)
                curveToRelative(-0.11f, 0.43f, -0.51f, 0.75f, -0.98f, 0.75f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                curveToRelative(0f, -0.05f, 0.02f, -0.14f, 0.02f, -0.14f)
                arcToRelative(4.99f, 4.99f, 0f, false, true, 3.75f, -3.73f)
                curveToRelative(0.04f, 0f, 0.08f, -0.01f, 0.12f, -0.01f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                curveToRelative(0f, 0.46f, -0.32f, 0.86f, -0.75f, 0.97f)
                close()
                moveTo(18f, 6.06f)
                curveToRelative(0f, 0.51f, -0.37f, 0.92f, -0.86f, 0.99f)
                curveToRelative(-3.19f, 0.39f, -5.7f, 2.91f, -6.09f, 6.1f)
                arcTo(1.002f, 1.002f, 0f, false, true, 9.06f, 13f)
                verticalLineToRelative(-0.09f)
                curveToRelative(0.5f, -4.12f, 3.79f, -7.38f, 7.92f, -7.85f)
                horizontalLineToRelative(0.01f)
                curveToRelative(0.56f, 0f, 1.01f, 0.45f, 1.01f, 1f)
                close()
            }
        }.build()
        return _ConnectWithoutContact!!
    }

@Suppress("ObjectPropertyName")
private var _ConnectWithoutContact: ImageVector? = null
