package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.TakeoutDining: ImageVector
    get() {
        if (_TakeoutDining != null) {
            return _TakeoutDining!!
        }
        _TakeoutDining = ImageVector.Builder(
            name = "TakeoutDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(9.83f, 5f)
                lineToRelative(-2.8f, 2.73f)
                lineTo(7.12f, 9f)
                horizontalLineToRelative(9.75f)
                lineToRelative(0.09f, -1.27f)
                lineTo(14.16f, 5f)
                close()
                moveTo(7.79f, 18f)
                horizontalLineToRelative(8.44f)
                lineToRelative(0.51f, -7f)
                horizontalLineTo(7.28f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.59f, 6.05f)
                lineTo(19f, 7.63f)
                lineToRelative(0.03f, -0.56f)
                lineTo(14.98f, 3f)
                horizontalLineTo(9.02f)
                lineTo(4.97f, 7.07f)
                lineToRelative(0.03f, 0.5f)
                lineToRelative(-1.59f, -1.56f)
                lineTo(2f, 7.44f)
                lineToRelative(3.23f, 3.11f)
                lineToRelative(0.7f, 9.45f)
                horizontalLineToRelative(12.14f)
                lineToRelative(0.7f, -9.44f)
                lineTo(22f, 7.46f)
                lineToRelative(-1.41f, -1.41f)
                close()
                moveTo(16.23f, 18f)
                horizontalLineTo(7.79f)
                lineToRelative(-0.51f, -7f)
                horizontalLineToRelative(9.46f)
                lineToRelative(-0.51f, 7f)
                close()
                moveToRelative(0.64f, -9f)
                horizontalLineTo(7.12f)
                lineToRelative(-0.09f, -1.27f)
                lineTo(9.83f, 5f)
                horizontalLineToRelative(4.33f)
                lineToRelative(2.8f, 2.73f)
                lineTo(16.87f, 9f)
                close()
            }
        }.build()
        return _TakeoutDining!!
    }

@Suppress("ObjectPropertyName")
private var _TakeoutDining: ImageVector? = null
