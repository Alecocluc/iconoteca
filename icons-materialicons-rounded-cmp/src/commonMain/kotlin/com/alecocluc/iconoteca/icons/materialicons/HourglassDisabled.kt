package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HourglassDisabled: ImageVector
    get() {
        if (_HourglassDisabled != null) {
            return _HourglassDisabled!!
        }
        _HourglassDisabled = ImageVector.Builder(
            name = "HourglassDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.81f, 2.81f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                curveTo(1f, 3.2f, 1f, 3.83f, 1.39f, 4.22f)
                lineToRelative(8.19f, 8.19f)
                lineToRelative(-3f, 3.01f)
                curveToRelative(-0.37f, 0.38f, -0.58f, 0.89f, -0.58f, 1.42f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(0.86f, 0f, 1.58f, -0.54f, 1.87f, -1.3f)
                lineToRelative(1.91f, 1.91f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(16f, 19f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(9f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-2.5f)
                lineToRelative(2.84f, -2.84f)
                lineTo(16f, 18.83f)
                verticalLineTo(19f)
                close()
                moveTo(8f, 5f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(2.5f)
                lineToRelative(-2.84f, 2.84f)
                lineToRelative(1.25f, 1.25f)
                lineToRelative(3f, -2.99f)
                curveToRelative(0.38f, -0.38f, 0.59f, -0.89f, 0.59f, -1.42f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8f)
                curveToRelative(-0.86f, 0f, -1.58f, 0.54f, -1.87f, 1.3f)
                lineTo(8f, 5.17f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _HourglassDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassDisabled: ImageVector? = null
