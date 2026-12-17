package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Upload: ImageVector
    get() {
        if (_Upload != null) {
            return _Upload!!
        }
        _Upload = ImageVector.Builder(
            name = "Upload",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 184f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 188f, 184f)
                close()
                moveToRelative(36f, -68f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(56f)
                horizontalLineTo(36f)
                verticalLineTo(140f)
                horizontalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(32f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(136f)
                arcTo(20f, 20f, 0f, false, false, 224f, 116f)
                close()
                moveTo(88.49f, 80.49f)
                lineTo(116f, 53f)
                verticalLineToRelative(75f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(53f)
                lineToRelative(27.51f, 27.52f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, -17f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, 17f)
                close()
            }
        }.build()
        return _Upload!!
    }

@Suppress("ObjectPropertyName")
private var _Upload: ImageVector? = null
