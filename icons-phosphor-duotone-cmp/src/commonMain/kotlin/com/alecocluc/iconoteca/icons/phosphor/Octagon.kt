package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Octagon: ImageVector
    get() {
        if (_Octagon != null) {
            return _Octagon!!
        }
        _Octagon = ImageVector.Builder(
            name = "Octagon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 91.55f)
                verticalLineToRelative(72.9f)
                arcToRelative(8f, 8f, 0f, false, true, -2.34f, 5.66f)
                lineToRelative(-51.55f, 51.55f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, 2.34f)
                horizontalLineTo(91.55f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -2.34f)
                lineTo(34.34f, 170.11f)
                arcTo(8f, 8f, 0f, false, true, 32f, 164.45f)
                verticalLineTo(91.55f)
                arcToRelative(8f, 8f, 0f, false, true, 2.34f, -5.66f)
                lineTo(85.89f, 34.34f)
                arcTo(8f, 8f, 0f, false, true, 91.55f, 32f)
                horizontalLineToRelative(72.9f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 2.34f)
                lineToRelative(51.55f, 51.55f)
                arcTo(8f, 8f, 0f, false, true, 224f, 91.55f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.31f, 80.24f)
                lineTo(175.76f, 28.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 164.45f, 24f)
                horizontalLineTo(91.55f)
                arcToRelative(15.86f, 15.86f, 0f, false, false, -11.31f, 4.69f)
                lineTo(28.69f, 80.24f)
                arcTo(15.86f, 15.86f, 0f, false, false, 24f, 91.55f)
                verticalLineToRelative(72.9f)
                arcToRelative(15.86f, 15.86f, 0f, false, false, 4.69f, 11.31f)
                lineToRelative(51.55f, 51.55f)
                arcTo(15.86f, 15.86f, 0f, false, false, 91.55f, 232f)
                horizontalLineToRelative(72.9f)
                arcToRelative(15.86f, 15.86f, 0f, false, false, 11.31f, -4.69f)
                lineToRelative(51.55f, -51.55f)
                arcTo(15.86f, 15.86f, 0f, false, false, 232f, 164.45f)
                verticalLineTo(91.55f)
                arcTo(15.86f, 15.86f, 0f, false, false, 227.31f, 80.24f)
                close()
                moveTo(216f, 164.45f)
                lineTo(164.45f, 216f)
                horizontalLineTo(91.55f)
                lineTo(40f, 164.45f)
                verticalLineTo(91.55f)
                lineTo(91.55f, 40f)
                horizontalLineToRelative(72.9f)
                lineTo(216f, 91.55f)
                close()
            }
        }.build()
        return _Octagon!!
    }

@Suppress("ObjectPropertyName")
private var _Octagon: ImageVector? = null
