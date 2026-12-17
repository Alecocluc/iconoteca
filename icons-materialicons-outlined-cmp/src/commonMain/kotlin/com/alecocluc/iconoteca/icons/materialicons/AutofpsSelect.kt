package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AutofpsSelect: ImageVector
    get() {
        if (_AutofpsSelect != null) {
            return _AutofpsSelect!!
        }
        _AutofpsSelect = ImageVector.Builder(
            name = "AutofpsSelect",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.03f, 6.3f)
                horizontalLineToRelative(-0.06f)
                lineToRelative(-1.02f, 2.89f)
                horizontalLineToRelative(2.1f)
                close()
                moveTo(3f, 17f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineTo(3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 15f)
                curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f)
                reflectiveCurveToRelative(-2.69f, -6f, -6f, -6f)
                reflectiveCurveToRelative(-6f, 2.69f, -6f, 6f)
                reflectiveCurveToRelative(2.69f, 6f, 6f, 6f)
                close()
                moveToRelative(-0.63f, -10f)
                horizontalLineToRelative(1.25f)
                lineToRelative(2.63f, 7f)
                horizontalLineToRelative(-1.21f)
                lineToRelative(-0.63f, -1.79f)
                horizontalLineToRelative(-2.83f)
                lineTo(9.96f, 12f)
                horizontalLineTo(8.74f)
                lineToRelative(2.63f, -7f)
                close()
                moveTo(7f, 17f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineTo(7f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _AutofpsSelect!!
    }

@Suppress("ObjectPropertyName")
private var _AutofpsSelect: ImageVector? = null
