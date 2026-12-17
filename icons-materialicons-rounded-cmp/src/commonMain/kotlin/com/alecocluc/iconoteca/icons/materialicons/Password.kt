package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Password: ImageVector
    get() {
        if (_Password != null) {
            return _Password!!
        }
        _Password = ImageVector.Builder(
            name = "Password",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 17f)
                horizontalLineToRelative(18f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(-0.5f, -4.43f)
                curveToRelative(0.36f, 0.21f, 0.82f, 0.08f, 1.03f, -0.28f)
                lineToRelative(0.47f, -0.82f)
                lineToRelative(0.48f, 0.83f)
                curveToRelative(0.21f, 0.36f, 0.67f, 0.48f, 1.03f, 0.28f)
                curveToRelative(0.36f, -0.21f, 0.48f, -0.66f, 0.28f, -1.02f)
                lineToRelative(-0.49f, -0.84f)
                horizontalLineToRelative(0.95f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                reflectiveCurveToRelative(-0.34f, -0.75f, -0.75f, -0.75f)
                horizontalLineTo(5.3f)
                lineToRelative(0.47f, -0.82f)
                curveToRelative(0.21f, -0.36f, 0.09f, -0.82f, -0.27f, -1.03f)
                arcToRelative(0.764f, 0.764f, 0f, false, false, -1.03f, 0.28f)
                lineTo(4f, 8.47f)
                lineToRelative(-0.47f, -0.82f)
                arcToRelative(0.764f, 0.764f, 0f, false, false, -1.03f, -0.28f)
                curveToRelative(-0.36f, 0.21f, -0.48f, 0.67f, -0.27f, 1.03f)
                lineToRelative(0.47f, 0.82f)
                horizontalLineToRelative(-0.95f)
                curveToRelative(-0.41f, 0f, -0.75f, 0.34f, -0.75f, 0.75f)
                reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(0.95f)
                lineToRelative(-0.48f, 0.83f)
                curveToRelative(-0.2f, 0.36f, -0.08f, 0.82f, 0.28f, 1.02f)
                close()
                moveToRelative(8f, 0f)
                curveToRelative(0.36f, 0.21f, 0.82f, 0.08f, 1.03f, -0.28f)
                lineToRelative(0.47f, -0.82f)
                lineToRelative(0.48f, 0.83f)
                curveToRelative(0.21f, 0.36f, 0.67f, 0.48f, 1.03f, 0.28f)
                curveToRelative(0.36f, -0.21f, 0.48f, -0.66f, 0.28f, -1.02f)
                lineToRelative(-0.48f, -0.83f)
                horizontalLineToRelative(0.95f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                reflectiveCurveToRelative(-0.34f, -0.75f, -0.75f, -0.75f)
                horizontalLineToRelative(-0.96f)
                lineToRelative(0.47f, -0.82f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, -0.27f, -1.03f)
                arcToRelative(0.746f, 0.746f, 0f, false, false, -1.02f, 0.27f)
                lineToRelative(-0.48f, 0.82f)
                lineToRelative(-0.47f, -0.82f)
                arcToRelative(0.742f, 0.742f, 0f, false, false, -1.02f, -0.27f)
                curveToRelative(-0.36f, 0.21f, -0.48f, 0.67f, -0.27f, 1.03f)
                lineToRelative(0.47f, 0.82f)
                horizontalLineToRelative(-0.96f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, -0.75f, 0.74f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(0.95f)
                lineToRelative(-0.48f, 0.83f)
                curveToRelative(-0.2f, 0.36f, -0.08f, 0.82f, 0.28f, 1.02f)
                close()
                moveTo(23f, 9.97f)
                curveToRelative(0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f)
                horizontalLineToRelative(-0.95f)
                lineToRelative(0.47f, -0.82f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, -0.27f, -1.03f)
                arcToRelative(0.746f, 0.746f, 0f, false, false, -1.02f, 0.27f)
                lineToRelative(-0.48f, 0.83f)
                lineToRelative(-0.47f, -0.82f)
                arcToRelative(0.742f, 0.742f, 0f, false, false, -1.02f, -0.27f)
                curveToRelative(-0.36f, 0.21f, -0.48f, 0.67f, -0.27f, 1.03f)
                lineToRelative(0.47f, 0.82f)
                horizontalLineToRelative(-0.95f)
                arcToRelative(0.743f, 0.743f, 0f, false, false, -0.76f, 0.74f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(0.95f)
                lineToRelative(-0.48f, 0.83f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, 0.28f, 1.02f)
                curveToRelative(0.36f, 0.21f, 0.82f, 0.08f, 1.03f, -0.28f)
                lineToRelative(0.47f, -0.82f)
                lineToRelative(0.48f, 0.83f)
                curveToRelative(0.21f, 0.36f, 0.67f, 0.48f, 1.03f, 0.28f)
                curveToRelative(0.36f, -0.21f, 0.48f, -0.66f, 0.28f, -1.02f)
                lineToRelative(-0.48f, -0.83f)
                horizontalLineToRelative(0.95f)
                curveToRelative(0.4f, -0.01f, 0.74f, -0.35f, 0.74f, -0.76f)
                close()
            }
        }.build()
        return _Password!!
    }

@Suppress("ObjectPropertyName")
private var _Password: ImageVector? = null
