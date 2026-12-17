package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Hive: ImageVector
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
                moveToRelative(13.79f, 8f)
                lineToRelative(1.8f, -3f)
                lineToRelative(-1.8f, -3f)
                horizontalLineToRelative(-3.58f)
                lineToRelative(-1.8f, 3f)
                lineToRelative(1.8f, 3f)
                close()
                moveToRelative(-3.58f, 1f)
                lineToRelative(-1.8f, 3f)
                lineToRelative(1.8f, 3f)
                horizontalLineToRelative(3.58f)
                lineToRelative(1.8f, -3f)
                lineToRelative(-1.8f, -3f)
                close()
                moveToRelative(6.24f, 2.51f)
                horizontalLineToRelative(3.59f)
                lineToRelative(1.79f, -3f)
                lineToRelative(-1.79f, -3f)
                horizontalLineToRelative(-3.59f)
                lineToRelative(-1.8f, 3f)
                close()
                moveToRelative(3.59f, 1f)
                horizontalLineToRelative(-3.59f)
                lineToRelative(-1.8f, 3f)
                lineToRelative(1.8f, 3f)
                horizontalLineToRelative(3.59f)
                lineToRelative(1.79f, -3f)
                close()
                moveToRelative(-12.49f, -1f)
                lineToRelative(1.8f, -3f)
                lineToRelative(-1.8f, -3f)
                horizontalLineTo(3.96f)
                lineToRelative(-1.79f, 3f)
                lineToRelative(1.79f, 3f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineTo(3.96f)
                lineToRelative(-1.79f, 3f)
                lineToRelative(1.79f, 3f)
                horizontalLineToRelative(3.59f)
                lineToRelative(1.8f, -3f)
                close()
                moveTo(10.21f, 16f)
                lineToRelative(-1.8f, 3f)
                lineToRelative(1.8f, 3f)
                horizontalLineToRelative(3.58f)
                lineToRelative(1.8f, -3f)
                lineToRelative(-1.8f, -3f)
                close()
            }
        }.build()
        return _Hive!!
    }

@Suppress("ObjectPropertyName")
private var _Hive: ImageVector? = null
