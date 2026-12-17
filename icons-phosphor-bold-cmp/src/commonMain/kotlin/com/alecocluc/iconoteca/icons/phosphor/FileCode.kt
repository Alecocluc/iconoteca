package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileCode: ImageVector
    get() {
        if (_FileCode != null) {
            return _FileCode!!
        }
        _FileCode = ImageVector.Builder(
            name = "FileCode",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180.49f, 143.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(155f, 152f)
                lineToRelative(-15.52f, -15.51f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                close()
                moveToRelative(-64f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(24f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(101f, 152f)
                lineToRelative(15.52f, -15.51f)
                arcTo(12f, 12f, 0f, false, false, 116.49f, 119.51f)
                close()
                moveTo(220f, 88f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, true, 56f, 20f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 8.49f, 3.52f)
                lineToRelative(56f, 56f)
                arcTo(12f, 12f, 0f, false, true, 220f, 88f)
                close()
                moveTo(160f, 57f)
                verticalLineTo(80f)
                horizontalLineToRelative(23f)
                close()
                moveToRelative(36f, 155f)
                verticalLineTo(104f)
                horizontalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(44f)
                horizontalLineTo(60f)
                verticalLineTo(212f)
                close()
            }
        }.build()
        return _FileCode!!
    }

@Suppress("ObjectPropertyName")
private var _FileCode: ImageVector? = null
