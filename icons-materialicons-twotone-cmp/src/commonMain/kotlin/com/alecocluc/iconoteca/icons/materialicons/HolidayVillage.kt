package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.HolidayVillage: ImageVector
    get() {
        if (_HolidayVillage != null) {
            return _HolidayVillage!!
        }
        _HolidayVillage = ImageVector.Builder(
            name = "HolidayVillage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(8f, 6.83f)
                lineToRelative(-4f, 4f)
                verticalLineTo(18f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-7.17f)
                lineToRelative(-4f, -4f)
                close()
                moveTo(9f, 13f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8f, 4f)
                lineToRelative(-6f, 6f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(12f)
                verticalLineTo(10f)
                lineTo(8f, 4f)
                close()
                moveToRelative(4f, 14f)
                horizontalLineTo(9f)
                verticalLineToRelative(-3f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                horizontalLineTo(4f)
                verticalLineToRelative(-7.17f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
                verticalLineTo(18f)
                close()
                moveToRelative(-3f, -5f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(9f, 7f)
                verticalLineTo(8.35f)
                lineTo(13.65f, 4f)
                horizontalLineToRelative(-2.83f)
                lineTo(16f, 9.18f)
                verticalLineTo(20f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(4f, 0f)
                verticalLineTo(6.69f)
                lineTo(19.31f, 4f)
                horizontalLineToRelative(-2.83f)
                lineTo(20f, 7.52f)
                verticalLineTo(20f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _HolidayVillage!!
    }

@Suppress("ObjectPropertyName")
private var _HolidayVillage: ImageVector? = null
