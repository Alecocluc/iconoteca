package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ModelTraining: ImageVector
    get() {
        if (_ModelTraining != null) {
            return _ModelTraining!!
        }
        _ModelTraining = ImageVector.Builder(
            name = "ModelTraining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 13.5f)
                curveToRelative(0f, 2f, -2.5f, 3.5f, -2.5f, 5f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, -1.5f, -2.5f, -3f, -2.5f, -5f)
                curveToRelative(0f, -1.93f, 1.57f, -3.5f, 3.5f, -3.5f)
                reflectiveCurveToRelative(3.5f, 1.57f, 3.5f, 3.5f)
                close()
                moveToRelative(-2.5f, 6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(6f, -6.5f)
                curveToRelative(0f, 1.39f, -0.41f, 2.69f, -1.12f, 3.78f)
                arcToRelative(1f, 1f, 0f, false, false, 0.14f, 1.24f)
                curveToRelative(0.44f, 0.44f, 1.2f, 0.38f, 1.54f, -0.15f)
                arcTo(8.9f, 8.9f, 0f, false, false, 21f, 13f)
                curveToRelative(0f, -2.36f, -0.91f, -4.51f, -2.4f, -6.12f)
                curveToRelative(-0.39f, -0.42f, -1.05f, -0.43f, -1.45f, -0.03f)
                curveToRelative(-0.38f, 0.38f, -0.38f, 0.99f, -0.02f, 1.39f)
                arcTo(6.97f, 6.97f, 0f, false, true, 19f, 13f)
                close()
                moveToRelative(-3.35f, -8.35f)
                lineToRelative(-2.79f, -2.79f)
                arcToRelative(0.501f, 0.501f, 0f, false, false, -0.86f, 0.35f)
                verticalLineTo(4f)
                arcToRelative(9f, 9f, 0f, false, false, -7.56f, 13.88f)
                curveToRelative(0.34f, 0.53f, 1.1f, 0.59f, 1.54f, 0.15f)
                curveToRelative(0.33f, -0.33f, 0.39f, -0.84f, 0.14f, -1.23f)
                curveToRelative(-1.39f, -2.15f, -1.64f, -5.1f, 0.13f, -8f)
                curveTo(7.45f, 6.85f, 9.71f, 5.81f, 12f, 6f)
                verticalLineToRelative(1.79f)
                curveToRelative(0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f)
                lineToRelative(2.79f, -2.79f)
                curveToRelative(0.2f, -0.19f, 0.2f, -0.51f, 0.01f, -0.7f)
                close()
            }
        }.build()
        return _ModelTraining!!
    }

@Suppress("ObjectPropertyName")
private var _ModelTraining: ImageVector? = null
