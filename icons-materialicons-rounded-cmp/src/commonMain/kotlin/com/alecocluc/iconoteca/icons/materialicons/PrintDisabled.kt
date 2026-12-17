package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PrintDisabled: ImageVector
    get() {
        if (_PrintDisabled != null) {
            return _PrintDisabled!!
        }
        _PrintDisabled = ImageVector.Builder(
            name = "PrintDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.12f, 2.32f)
                arcTo(0.996f, 0.996f, 0f, true, false, 0.71f, 3.73f)
                lineTo(4.98f, 8f)
                arcTo(2.998f, 2.998f, 0f, false, false, 2f, 11f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(0.55f, 0f, 1.04f, -0.22f, 1.4f, -0.58f)
                lineToRelative(2.83f, 2.83f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(2.12f, 2.32f)
                close()
                moveTo(15f, 19f)
                horizontalLineTo(9f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2.98f)
                lineToRelative(4.72f, 4.72f)
                curveToRelative(-0.19f, 0.17f, -0.43f, 0.28f, -0.7f, 0.28f)
                close()
                moveToRelative(4f, -11f)
                horizontalLineToRelative(-8.37f)
                lineToRelative(9f, 9f)
                horizontalLineTo(20f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                close()
                moveToRelative(0f, 4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(-2f, -5f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(7f)
                curveToRelative(-0.37f, 0f, -0.68f, 0.21f, -0.85f, 0.51f)
                lineTo(9.63f, 7f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _PrintDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PrintDisabled: ImageVector? = null
