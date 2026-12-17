package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.WindPower: ImageVector
    get() {
        if (_WindPower != null) {
            return _WindPower!!
        }
        _WindPower = ImageVector.Builder(
            name = "WindPower",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                close()
                moveTo(1f, 7f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(1f)
                close()
                moveToRelative(2f, 12f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(12.32f, -6.91f)
                lineToRelative(5.42f, -9.04f)
                lineTo(17.32f, 1f)
                lineTo(12f, 5.97f)
                verticalLineToRelative(4.74f)
                arcToRelative(2.485f, 2.485f, 0f, false, true, 3.32f, 1.38f)
                close()
                moveTo(10.5f, 13f)
                curveToRelative(0f, -0.82f, 0.4f, -1.54f, 1.01f, -2f)
                horizontalLineTo(1f)
                verticalLineToRelative(4f)
                lineToRelative(7f, 2f)
                lineToRelative(3.44f, -2.06f)
                arcTo(2.48f, 2.48f, 0f, false, true, 10.5f, 13f)
                close()
                moveToRelative(9.67f, 10f)
                lineTo(23f, 20.17f)
                lineToRelative(-3.54f, -6.36f)
                lineToRelative(-3.98f, -1f)
                curveToRelative(0f, 0.06f, 0.02f, 0.12f, 0.02f, 0.19f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                curveToRelative(-0.36f, 0f, -0.69f, -0.08f, -1f, -0.21f)
                verticalLineTo(21f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                verticalLineToRelative(-4.17f)
                lineTo(20.17f, 23f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 13f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
        }.build()
        return _WindPower!!
    }

@Suppress("ObjectPropertyName")
private var _WindPower: ImageVector? = null
