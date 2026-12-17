package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MagicWand: ImageVector
    get() {
        if (_MagicWand != null) {
            return _MagicWand!!
        }
        _MagicWand = ImageVector.Builder(
            name = "MagicWand",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252f, 152f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(228f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(164f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(12f)
                verticalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(12f)
                arcTo(12f, 12f, 0f, false, true, 252f, 152f)
                close()
                moveTo(56f, 76f)
                horizontalLineTo(68f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(76f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, -24f)
                horizontalLineTo(92f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(52f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveTo(184f, 188f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(222.14f, 82.83f)
                lineTo(82.82f, 222.14f)
                arcToRelative(20f, 20f, 0f, false, true, -28.28f, 0f)
                lineTo(33.85f, 201.46f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -28.29f)
                lineTo(173.17f, 33.86f)
                arcToRelative(20f, 20f, 0f, false, true, 28.28f, 0f)
                lineToRelative(20.69f, 20.68f)
                arcTo(20f, 20f, 0f, false, true, 222.14f, 82.83f)
                close()
                moveTo(159f, 112f)
                lineTo(144f, 97f)
                lineTo(53.65f, 187.31f)
                lineToRelative(15f, 15f)
                close()
                moveToRelative(43.31f, -43.31f)
                lineToRelative(-15f, -15f)
                lineTo(161f, 80f)
                lineToRelative(15f, 15f)
                close()
            }
        }.build()
        return _MagicWand!!
    }

@Suppress("ObjectPropertyName")
private var _MagicWand: ImageVector? = null
