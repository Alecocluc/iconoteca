package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Factory: ImageVector
    get() {
        if (_Factory != null) {
            return _Factory!!
        }
        _Factory = ImageVector.Builder(
            name = "Factory",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 176f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(28f)
                arcTo(4f, 4f, 0f, false, true, 112f, 176f)
                close()
                moveToRelative(64f, -4f)
                horizontalLineTo(148f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(68f, 44f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(36f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 6.4f, -3.2f)
                lineTo(100f, 128f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 6.4f, -3.2f)
                lineToRelative(44.14f, 33.11f)
                lineTo(163.06f, 30.3f)
                arcTo(12.06f, 12.06f, 0f, false, true, 174.94f, 20f)
                horizontalLineToRelative(18.12f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, 11.88f, 10.3f)
                lineToRelative(15f, 105.13f)
                arcToRelative(3.64f, 3.64f, 0f, false, true, 0f, 0.57f)
                verticalLineToRelative(76f)
                horizontalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 244f, 216f)
                close()
                moveToRelative(-86.16f, -92.62f)
                lineTo(169.33f, 132f)
                horizontalLineToRelative(42.06f)
                lineTo(197f, 31.43f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -3.43f)
                horizontalLineTo(174.94f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 3.43f)
                close()
                moveTo(44f, 212f)
                horizontalLineTo(212f)
                verticalLineTo(140f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, -2.4f, -0.8f)
                lineTo(108f, 96f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -6.4f, 3.2f)
                lineTo(44f, 96f)
                close()
            }
        }.build()
        return _Factory!!
    }

@Suppress("ObjectPropertyName")
private var _Factory: ImageVector? = null
