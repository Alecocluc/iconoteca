package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChartPolar: ImageVector
    get() {
        if (_ChartPolar != null) {
            return _ChartPolar!!
        }
        _ChartPolar = ImageVector.Builder(
            name = "ChartPolar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(89.8f, 96f)
                horizontalLineTo(189.7f)
                arcTo(62.07f, 62.07f, 0f, false, false, 134f, 66.3f)
                verticalLineTo(38.2f)
                arcTo(90.15f, 90.15f, 0f, false, true, 217.8f, 122f)
                close()
                moveTo(122f, 122f)
                horizontalLineTo(78.37f)
                arcTo(50.09f, 50.09f, 0f, false, true, 122f, 78.37f)
                close()
                moveToRelative(0f, 12f)
                verticalLineToRelative(43.63f)
                arcTo(50.09f, 50.09f, 0f, false, true, 78.37f, 134f)
                close()
                moveToRelative(12f, 0f)
                horizontalLineToRelative(43.63f)
                arcTo(50.09f, 50.09f, 0f, false, true, 134f, 177.63f)
                close()
                moveToRelative(0f, -12f)
                verticalLineTo(78.37f)
                arcTo(50.09f, 50.09f, 0f, false, true, 177.63f, 122f)
                close()
                moveTo(122f, 38.2f)
                verticalLineTo(66.3f)
                arcTo(62.07f, 62.07f, 0f, false, false, 66.3f, 122f)
                horizontalLineTo(38.2f)
                arcTo(90.15f, 90.15f, 0f, false, true, 122f, 38.2f)
                close()
                moveTo(38.2f, 134f)
                horizontalLineTo(66.3f)
                arcTo(62.07f, 62.07f, 0f, false, false, 122f, 189.7f)
                verticalLineToRelative(28.1f)
                arcTo(90.15f, 90.15f, 0f, false, true, 38.2f, 134f)
                close()
                moveTo(134f, 217.8f)
                verticalLineTo(189.7f)
                arcTo(62.07f, 62.07f, 0f, false, false, 189.7f, 134f)
                horizontalLineToRelative(28.1f)
                arcTo(90.15f, 90.15f, 0f, false, true, 134f, 217.8f)
                close()
            }
        }.build()
        return _ChartPolar!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPolar: ImageVector? = null
