package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NoLuggage: ImageVector
    get() {
        if (_NoLuggage != null) {
            return _NoLuggage!!
        }
        _NoLuggage = ImageVector.Builder(
            name = "NoLuggage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 9f)
                verticalLineToRelative(0.92f)
                lineToRelative(1.75f, 1.75f)
                verticalLineTo(9f)
                horizontalLineTo(16f)
                verticalLineToRelative(4.17f)
                lineToRelative(3f, 3f)
                verticalLineTo(6f)
                horizontalLineToRelative(-4f)
                verticalLineTo(2f)
                horizontalLineTo(9f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-0.17f)
                lineToRelative(3f, 3f)
                horizontalLineToRelative(0.92f)
                close()
                moveTo(10.5f, 3.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(10.69f, 17.69f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(5f, 7.83f)
                verticalLineTo(21f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1.17f)
                lineToRelative(1.61f, 1.61f)
                lineToRelative(1.41f, -1.42f)
                close()
                moveTo(8f, 18f)
                verticalLineToRelative(-7.17f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(18f)
                horizontalLineTo(8f)
                close()
                moveToRelative(3.25f, 0f)
                verticalLineToRelative(-3.92f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _NoLuggage!!
    }

@Suppress("ObjectPropertyName")
private var _NoLuggage: ImageVector? = null
