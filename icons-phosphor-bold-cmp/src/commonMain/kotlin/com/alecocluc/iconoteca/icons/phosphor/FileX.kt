package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileX: ImageVector
    get() {
        if (_FileX != null) {
            return _FileX!!
        }
        _FileX = ImageVector.Builder(
            name = "FileX",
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
                moveTo(183f, 80f)
                horizontalLineTo(160f)
                verticalLineTo(57f)
                close()
                moveTo(60f, 212f)
                verticalLineTo(44f)
                horizontalLineToRelative(76f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                verticalLineTo(212f)
                close()
                moveToRelative(100.49f, -75.51f)
                lineTo(145f, 152f)
                lineToRelative(15.52f, 15.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(128f, 169f)
                lineToRelative(-15.51f, 15.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(111f, 152f)
                lineTo(95.51f, 136.49f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(128f, 135f)
                lineToRelative(15.51f, -15.52f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 17f)
                close()
            }
        }.build()
        return _FileX!!
    }

@Suppress("ObjectPropertyName")
private var _FileX: ImageVector? = null
