package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Transcribe: ImageVector
    get() {
        if (_Transcribe != null) {
            return _Transcribe!!
        }
        _Transcribe = ImageVector.Builder(
            name = "Transcribe",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.54f, 10.28f)
                arcToRelative(3.29f, 3.29f, 0f, false, true, 0f, -2.54f)
                curveToRelative(0.19f, -0.45f, 0.1f, -0.96f, -0.24f, -1.3f)
                lineToRelative(-0.1f, -0.1f)
                curveToRelative(-0.56f, -0.56f, -1.51f, -0.44f, -1.88f, 0.26f)
                curveToRelative(-0.8f, 1.48f, -0.79f, 3.24f, 0.03f, 4.79f)
                curveToRelative(0.37f, 0.69f, 1.31f, 0.83f, 1.86f, 0.27f)
                lineToRelative(0.1f, -0.1f)
                curveToRelative(0.34f, -0.33f, 0.42f, -0.84f, 0.23f, -1.28f)
                close()
                moveToRelative(-3.72f, 4.83f)
                curveToRelative(0.4f, -0.4f, 0.46f, -1.02f, 0.13f, -1.48f)
                curveToRelative(-1.97f, -2.73f, -1.96f, -6.39f, 0.01f, -9.23f)
                curveToRelative(0.32f, -0.47f, 0.26f, -1.1f, -0.14f, -1.5f)
                curveToRelative(-0.5f, -0.5f, -1.34f, -0.46f, -1.78f, 0.1f)
                curveToRelative(-2.73f, 3.54f, -2.73f, 8.36f, 0.02f, 12f)
                curveToRelative(0.43f, 0.56f, 1.27f, 0.61f, 1.76f, 0.11f)
                close()
                moveTo(9f, 13f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                close()
                moveToRelative(6.39f, 2.56f)
                curveTo(13.71f, 14.7f, 11.53f, 14f, 9f, 14f)
                reflectiveCurveToRelative(-4.71f, 0.7f, -6.39f, 1.56f)
                arcTo(2.97f, 2.97f, 0f, false, false, 1f, 18.22f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(14f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1.78f)
                curveToRelative(0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f)
                close()
            }
        }.build()
        return _Transcribe!!
    }

@Suppress("ObjectPropertyName")
private var _Transcribe: ImageVector? = null
