package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NotePencil: ImageVector
    get() {
        if (_NotePencil != null) {
            return _NotePencil!!
        }
        _NotePencil = ImageVector.Builder(
            name = "NotePencil",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.49f, 55.51f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-96f, 96f)
                arcTo(12f, 12f, 0f, false, false, 84f, 128f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 8.49f, -3.51f)
                lineToRelative(96f, -96f)
                arcTo(12f, 12f, 0f, false, false, 232.49f, 55.51f)
                close()
                moveTo(192f, 49f)
                lineToRelative(15f, 15f)
                lineTo(196f, 75f)
                lineTo(181f, 60f)
                close()
                moveToRelative(-69f, 99f)
                horizontalLineTo(108f)
                verticalLineTo(133f)
                lineToRelative(56f, -56f)
                lineToRelative(15f, 15f)
                close()
                moveToRelative(105f, -15.43f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, true, 48f, 28f)
                horizontalLineToRelative(75.43f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(52f)
                verticalLineTo(204f)
                horizontalLineTo(204f)
                verticalLineTo(132.57f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _NotePencil!!
    }

@Suppress("ObjectPropertyName")
private var _NotePencil: ImageVector? = null
