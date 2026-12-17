package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Fluorescent: ImageVector
    get() {
        if (_Fluorescent != null) {
            return _Fluorescent!!
        }
        _Fluorescent = ImageVector.Builder(
            name = "Fluorescent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 15f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(5f, -13f)
                curveToRelative(-0.56f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(7.79f, 3.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-0.38f, 0.38f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(0.38f, -0.38f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                close()
                moveTo(12f, 22f)
                curveToRelative(0.56f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(5.99f, -3.59f)
                lineToRelative(0.38f, 0.39f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(19.4f, 17f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                close()
                moveTo(6f, 5.69f)
                lineToRelative(-0.39f, -0.38f)
                arcTo(0.996f, 0.996f, 0f, true, false, 4.2f, 6.72f)
                lineToRelative(0.39f, 0.38f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                curveToRelative(0.38f, -0.39f, 0.38f, -1.03f, 0f, -1.41f)
                close()
                moveToRelative(-1.8f, 13.1f)
                curveToRelative(0.39f, 0.4f, 1.03f, 0.4f, 1.42f, 0f)
                lineTo(6f, 18.4f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                lineToRelative(-0.39f, 0.39f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                close()
            }
        }.build()
        return _Fluorescent!!
    }

@Suppress("ObjectPropertyName")
private var _Fluorescent: ImageVector? = null
