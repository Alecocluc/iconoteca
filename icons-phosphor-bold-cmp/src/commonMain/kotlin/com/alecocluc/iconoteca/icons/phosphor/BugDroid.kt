package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BugDroid: ImageVector
    get() {
        if (_BugDroid != null) {
            return _BugDroid!!
        }
        _BugDroid = ImageVector.Builder(
            name = "BugDroid",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(197.35f, 43.62f)
                lineToRelative(11.14f, -11.13f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(179.34f, 27.69f)
                arcToRelative(91.84f, 91.84f, 0f, false, false, -102.68f, 0f)
                lineTo(64.49f, 15.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(58.65f, 43.62f)
                arcTo(91.58f, 91.58f, 0f, false, false, 36f, 104f)
                verticalLineToRelative(40f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                verticalLineTo(104f)
                arcTo(91.58f, 91.58f, 0f, false, false, 197.35f, 43.62f)
                close()
                moveTo(196f, 104f)
                verticalLineToRelative(4f)
                horizontalLineTo(60f)
                verticalLineToRelative(-4f)
                arcToRelative(68f, 68f, 0f, false, true, 136f, 0f)
                close()
                moveTo(128f, 212f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, -68f, -68f)
                verticalLineTo(132f)
                horizontalLineTo(196f)
                verticalLineToRelative(12f)
                arcTo(68.07f, 68.07f, 0f, false, true, 128f, 212f)
                close()
                moveTo(140f, 80f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 140f, 80f)
                close()
                moveTo(84f, 80f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 84f, 80f)
                close()
            }
        }.build()
        return _BugDroid!!
    }

@Suppress("ObjectPropertyName")
private var _BugDroid: ImageVector? = null
