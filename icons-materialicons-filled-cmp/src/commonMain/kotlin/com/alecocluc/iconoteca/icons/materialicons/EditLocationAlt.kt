package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.EditLocationAlt: ImageVector
    get() {
        if (_EditLocationAlt != null) {
            return _EditLocationAlt!!
        }
        _EditLocationAlt = ImageVector.Builder(
            name = "EditLocationAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.95f, 13f)
                horizontalLineTo(9f)
                verticalLineTo(8.05f)
                lineToRelative(5.61f, -5.61f)
                arcTo(8.17f, 8.17f, 0f, false, false, 12f, 2f)
                curveToRelative(-4.2f, 0f, -8f, 3.22f, -8f, 8.2f)
                curveToRelative(0f, 3.32f, 2.67f, 7.25f, 8f, 11.8f)
                curveToRelative(5.33f, -4.55f, 8f, -8.48f, 8f, -11.8f)
                curveToRelative(0f, -1.01f, -0.16f, -1.94f, -0.45f, -2.8f)
                lineToRelative(-5.6f, 5.6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 11f)
                horizontalLineToRelative(2.12f)
                lineToRelative(6.16f, -6.16f)
                lineToRelative(-2.12f, -2.12f)
                lineTo(11f, 8.88f)
                close()
                moveToRelative(9.71f, -9f)
                lineTo(20f, 1.29f)
                curveToRelative(-0.2f, -0.19f, -0.45f, -0.29f, -0.71f, -0.29f)
                curveToRelative(-0.13f, 0f, -0.48f, 0.07f, -0.71f, 0.29f)
                lineToRelative(-0.72f, 0.72f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(0.72f, -0.72f)
                curveToRelative(0.4f, -0.39f, 0.4f, -1.02f, 0.01f, -1.41f)
                close()
            }
        }.build()
        return _EditLocationAlt!!
    }

@Suppress("ObjectPropertyName")
private var _EditLocationAlt: ImageVector? = null
