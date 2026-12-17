package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Houseboat: ImageVector
    get() {
        if (_Houseboat != null) {
            return _Houseboat!!
        }
        _Houseboat = ImageVector.Builder(
            name = "Houseboat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 17.83f)
                curveToRelative(0f, -0.42f, -0.27f, -0.8f, -0.67f, -0.94f)
                curveToRelative(-0.71f, -0.27f, -1.12f, -0.89f, -2.66f, -0.89f)
                curveToRelative(-1.91f, 0f, -2.14f, 1f, -3.33f, 1f)
                curveToRelative(-1.24f, 0f, -1.39f, -1f, -3.34f, -1f)
                reflectiveCurveToRelative(-2.1f, 1f, -3.34f, 1f)
                curveToRelative(-1.19f, 0f, -1.42f, -1f, -3.33f, -1f)
                curveToRelative(-1.54f, 0f, -1.95f, 0.62f, -2.66f, 0.88f)
                curveToRelative(-0.4f, 0.15f, -0.67f, 0.52f, -0.67f, 0.95f)
                curveToRelative(0f, 0.7f, 0.69f, 1.19f, 1.35f, 0.95f)
                curveToRelative(0.8f, -0.29f, 1.18f, -0.78f, 2f, -0.78f)
                curveToRelative(1.19f, 0f, 1.42f, 1f, 3.33f, 1f)
                curveToRelative(1.95f, 0f, 2.08f, -1f, 3.32f, -1f)
                reflectiveCurveToRelative(1.37f, 1f, 3.32f, 1f)
                curveToRelative(1.91f, 0f, 2.14f, -1f, 3.33f, -1f)
                curveToRelative(0.83f, 0f, 1.21f, 0.49f, 2f, 0.78f)
                curveToRelative(0.66f, 0.24f, 1.35f, -0.26f, 1.35f, -0.95f)
                close()
                moveToRelative(-3.09f, -8.02f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -0.22f, -1.4f)
                lineToRelative(-6.1f, -4.47f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -1.18f, 0f)
                lineToRelative(-6.1f, 4.47f)
                curveToRelative(-0.45f, 0.33f, -0.54f, 0.95f, -0.22f, 1.4f)
                curveToRelative(0.33f, 0.45f, 0.95f, 0.54f, 1.4f, 0.22f)
                lineTo(7f, 9.65f)
                verticalLineTo(13f)
                horizontalLineTo(5.74f)
                curveToRelative(-0.27f, 0f, -0.52f, -0.11f, -0.71f, -0.29f)
                lineToRelative(-0.66f, -0.66f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(0.66f, 0.66f)
                curveToRelative(0.56f, 0.56f, 1.33f, 0.88f, 2.12f, 0.88f)
                horizontalLineToRelative(12.51f)
                curveToRelative(0.8f, 0f, 1.56f, -0.32f, 2.12f, -0.88f)
                lineToRelative(0.66f, -0.66f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                lineToRelative(-0.66f, 0.66f)
                curveToRelative(-0.18f, 0.18f, -0.44f, 0.29f, -0.7f, 0.29f)
                horizontalLineTo(17f)
                verticalLineTo(9.65f)
                lineToRelative(0.51f, 0.37f)
                curveToRelative(0.45f, 0.33f, 1.07f, 0.23f, 1.4f, -0.21f)
                close()
                moveTo(13f, 13f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _Houseboat!!
    }

@Suppress("ObjectPropertyName")
private var _Houseboat: ImageVector? = null
