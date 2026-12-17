package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.DoNotStep: ImageVector
    get() {
        if (_DoNotStep != null) {
            return _DoNotStep!!
        }
        _DoNotStep = ImageVector.Builder(
            name = "DoNotStep",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(1.39f, 4.22f)
                lineToRelative(7.9f, 7.9f)
                curveToRelative(0.18f, 0.2f, 0.18f, 0.5f, -0.01f, 0.7f)
                arcToRelative(0.485f, 0.485f, 0f, false, true, -0.7f, 0f)
                lineTo(6.87f, 11.1f)
                curveToRelative(-0.11f, 0.4f, -0.26f, 0.78f, -0.45f, 1.12f)
                lineToRelative(1.4f, 1.4f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                arcToRelative(0.485f, 0.485f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.27f, -1.27f)
                curveToRelative(-0.24f, 0.29f, -0.5f, 0.56f, -0.77f, 0.8f)
                lineToRelative(1.28f, 1.28f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                curveToRelative(-0.1f, 0.1f, -0.23f, 0.15f, -0.36f, 0.15f)
                reflectiveCurveToRelative(-0.26f, -0.05f, -0.35f, -0.15f)
                lineToRelative(-1.38f, -1.38f)
                curveToRelative(-0.69f, 0.46f, -1.39f, 0.79f, -1.97f, 1.02f)
                curveToRelative(-0.78f, 0.31f, -1.3f, 1.04f, -1.3f, 1.88f)
                verticalLineTo(20f)
                horizontalLineToRelative(9.5f)
                lineToRelative(3.33f, -3.33f)
                lineToRelative(5.94f, 5.94f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                close()
                moveToRelative(17.12f, 11.46f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(4.48f, -4.48f)
                lineTo(23f, 11.2f)
                lineToRelative(-4.49f, 4.48f)
                close()
                moveToRelative(2.37f, -6.6f)
                lineToRelative(-4.48f, 4.48f)
                lineToRelative(-7.1f, -7.09f)
                lineTo(13.8f, 2f)
                lineToRelative(7.08f, 7.08f)
                close()
            }
        }.build()
        return _DoNotStep!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotStep: ImageVector? = null
