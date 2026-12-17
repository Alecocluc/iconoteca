package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileArrowDown: ImageVector
    get() {
        if (_FileArrowDown != null) {
            return _FileArrowDown!!
        }
        _FileArrowDown = ImageVector.Builder(
            name = "FileArrowDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.49f, 79.52f)
                lineToRelative(-56f, -56f)
                arcTo(12f, 12f, 0f, false, false, 152f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216.49f, 79.52f)
                close()
                moveTo(160f, 57f)
                lineToRelative(23f, 23f)
                horizontalLineTo(160f)
                close()
                moveTo(60f, 212f)
                verticalLineTo(44f)
                horizontalLineToRelative(76f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                verticalLineTo(212f)
                close()
                moveToRelative(100.49f, -60.49f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(116f, 155f)
                verticalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(31f)
                lineToRelative(3.51f, -3.52f)
                arcTo(12f, 12f, 0f, false, true, 160.49f, 151.51f)
                close()
            }
        }.build()
        return _FileArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _FileArrowDown: ImageVector? = null
