package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Moped: ImageVector
    get() {
        if (_Moped != null) {
            return _Moped!!
        }
        _Moped = ImageVector.Builder(
            name = "Moped",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 124f)
                curveToRelative(-1.22f, 0f, -2.43f, 0.06f, -3.62f, 0.16f)
                lineTo(175.24f, 35.79f)
                arcTo(12f, 12f, 0f, false, false, 164f, 28f)
                horizontalLineTo(132f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(23.68f)
                lineToRelative(30.23f, 80.6f)
                arcTo(44.28f, 44.28f, 0f, false, false, 171f, 152f)
                horizontalLineToRelative(-29.2f)
                lineTo(119.24f, 91.79f)
                arcTo(12f, 12f, 0f, false, false, 108f, 84f)
                horizontalLineTo(28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2.92f)
                arcTo(60.14f, 60.14f, 0f, false, false, 0f, 164f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(4.74f)
                arcToRelative(44f, 44f, 0f, false, false, 86.52f, 0f)
                horizontalLineToRelative(65.48f)
                arcTo(44f, 44f, 0f, true, false, 212f, 124f)
                close()
                moveTo(48f, 130.05f)
                arcToRelative(12f, 12f, 0f, false, false, 8f, -11.32f)
                verticalLineTo(108f)
                horizontalLineTo(99.68f)
                lineToRelative(16.5f, 44f)
                horizontalLineTo(26.06f)
                arcTo(36f, 36f, 0f, false, true, 48f, 130.05f)
                close()
                moveTo(60f, 188f)
                arcToRelative(20f, 20f, 0f, false, true, -18.32f, -12f)
                horizontalLineTo(78.32f)
                arcTo(20f, 20f, 0f, false, true, 60f, 188f)
                close()
                moveToRelative(152f, 0f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 212f, 188f)
                close()
            }
        }.build()
        return _Moped!!
    }

@Suppress("ObjectPropertyName")
private var _Moped: ImageVector? = null
