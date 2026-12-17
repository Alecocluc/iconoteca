package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DeveloperBoardOff: ImageVector
    get() {
        if (_DeveloperBoardOff != null) {
            return _DeveloperBoardOff!!
        }
        _DeveloperBoardOff = ImageVector.Builder(
            name = "DeveloperBoardOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.83f, 5f)
                horizontalLineTo(18f)
                verticalLineToRelative(10.17f)
                lineTo(19.83f, 17f)
                horizontalLineTo(22f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(9f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                verticalLineTo(3f)
                horizontalLineTo(5.83f)
                lineToRelative(2f, 2f)
                close()
                moveTo(12f, 9.17f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3.17f)
                lineTo(12f, 9.17f)
                close()
                moveTo(9.83f, 7f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.17f)
                lineTo(9.83f, 7f)
                close()
                moveToRelative(4f, 4f)
                horizontalLineTo(16f)
                verticalLineToRelative(2.17f)
                lineTo(13.83f, 11f)
                close()
                moveToRelative(4.34f, 10f)
                lineToRelative(2.31f, 2.31f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.1f, 2.1f)
                lineTo(0.69f, 3.51f)
                lineTo(2f, 4.83f)
                verticalLineTo(21f)
                horizontalLineToRelative(16.17f)
                close()
                moveTo(4f, 19f)
                verticalLineTo(6.83f)
                lineToRelative(2f, 2f)
                verticalLineTo(12f)
                horizontalLineToRelative(3.17f)
                lineToRelative(1f, 1f)
                horizontalLineTo(6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-3.17f)
                lineToRelative(1f, 1f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _DeveloperBoardOff!!
    }

@Suppress("ObjectPropertyName")
private var _DeveloperBoardOff: ImageVector? = null
