package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Hive: ImageVector
    get() {
        if (_Hive != null) {
            return _Hive!!
        }
        _Hive = ImageVector.Builder(
            name = "Hive",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.5f, 9f)
                lineToRelative(-2.25f, -4f)
                horizontalLineToRelative(-3.31f)
                lineToRelative(-1.69f, -3f)
                horizontalLineToRelative(-4.5f)
                lineTo(8.06f, 5f)
                horizontalLineTo(4.75f)
                lineTo(2.5f, 9f)
                lineToRelative(1.69f, 3f)
                lineToRelative(-1.69f, 3f)
                lineToRelative(2.25f, 4f)
                horizontalLineToRelative(3.31f)
                lineToRelative(1.69f, 3f)
                horizontalLineToRelative(4.5f)
                lineToRelative(1.69f, -3f)
                horizontalLineToRelative(3.31f)
                lineToRelative(2.25f, -4f)
                lineToRelative(-1.69f, -3f)
                lineToRelative(1.69f, -3f)
                close()
                moveToRelative(-2.29f, 0f)
                lineToRelative(-1.12f, 2f)
                horizontalLineToRelative(-2.14f)
                lineToRelative(-1.12f, -2f)
                lineToRelative(1.12f, -2f)
                horizontalLineToRelative(2.14f)
                lineToRelative(1.12f, 2f)
                close()
                moveToRelative(-8.27f, 5f)
                lineToRelative(-1.12f, -2f)
                lineToRelative(1.12f, -2f)
                horizontalLineToRelative(2.12f)
                lineToRelative(1.12f, 2f)
                lineToRelative(-1.12f, 2f)
                horizontalLineToRelative(-2.12f)
                close()
                moveToRelative(2.14f, -10f)
                lineToRelative(1.12f, 1.98f)
                lineTo(13.06f, 8f)
                horizontalLineToRelative(-2.12f)
                lineTo(9.8f, 5.98f)
                lineTo(10.92f, 4f)
                horizontalLineToRelative(2.16f)
                close()
                moveTo(5.92f, 7f)
                horizontalLineToRelative(2.14f)
                lineToRelative(1.12f, 2f)
                lineToRelative(-1.12f, 2f)
                horizontalLineTo(5.92f)
                lineTo(4.79f, 9f)
                lineToRelative(1.13f, -2f)
                close()
                moveToRelative(-1.13f, 8f)
                lineToRelative(1.12f, -2f)
                horizontalLineToRelative(2.14f)
                lineToRelative(1.12f, 2f)
                lineToRelative(-1.12f, 2f)
                horizontalLineTo(5.92f)
                lineToRelative(-1.13f, -2f)
                close()
                moveToRelative(6.13f, 5f)
                lineTo(9.8f, 18.02f)
                lineTo(10.94f, 16f)
                horizontalLineToRelative(2.12f)
                lineToRelative(1.13f, 2.02f)
                lineTo(13.08f, 20f)
                horizontalLineToRelative(-2.16f)
                close()
                moveToRelative(7.16f, -3f)
                horizontalLineToRelative(-2.14f)
                lineToRelative(-1.12f, -2f)
                lineToRelative(1.12f, -2f)
                horizontalLineToRelative(2.14f)
                lineToRelative(1.12f, 2f)
                lineToRelative(-1.12f, 2f)
                close()
            }
        }.build()
        return _Hive!!
    }

@Suppress("ObjectPropertyName")
private var _Hive: ImageVector? = null
