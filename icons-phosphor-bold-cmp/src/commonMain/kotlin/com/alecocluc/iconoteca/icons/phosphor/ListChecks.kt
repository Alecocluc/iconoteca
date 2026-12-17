package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ListChecks: ImageVector
    get() {
        if (_ListChecks != null) {
            return _ListChecks!!
        }
        _ListChecks = ImageVector.Builder(
            name = "ListChecks",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(88f)
                arcTo(12f, 12f, 0f, false, true, 228f, 128f)
                close()
                moveTo(128f, 76f)
                horizontalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(88f, 104f)
                horizontalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(79.51f, 39.51f)
                lineTo(56f, 63f)
                lineToRelative(-7.51f, -7.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineToRelative(16f, 16f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                close()
                moveToRelative(0f, 64f)
                lineTo(56f, 127f)
                lineToRelative(-7.51f, -7.52f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 17f)
                lineToRelative(16f, 16f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                close()
                moveToRelative(0f, 64f)
                lineTo(56f, 191f)
                lineToRelative(-7.51f, -7.52f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 17f)
                lineToRelative(16f, 16f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                close()
            }
        }.build()
        return _ListChecks!!
    }

@Suppress("ObjectPropertyName")
private var _ListChecks: ImageVector? = null
