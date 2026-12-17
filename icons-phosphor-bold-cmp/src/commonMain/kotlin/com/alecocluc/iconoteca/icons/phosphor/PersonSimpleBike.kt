package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PersonSimpleBike: ImageVector
    get() {
        if (_PersonSimpleBike != null) {
            return _PersonSimpleBike!!
        }
        _PersonSimpleBike = ImageVector.Builder(
            name = "PersonSimpleBike",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 84f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 168f, 84f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 168f, 44f)
                close()
                moveToRelative(34f, 92f)
                arcToRelative(42f, 42f, 0f, true, false, 42f, 42f)
                arcTo(42f, 42f, 0f, false, false, 202f, 136f)
                close()
                moveToRelative(0f, 60f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 202f, 196f)
                close()
                moveTo(54f, 136f)
                arcToRelative(42f, 42f, 0f, true, false, 42f, 42f)
                arcTo(42f, 42f, 0f, false, false, 54f, 136f)
                close()
                moveToRelative(0f, 60f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 54f, 196f)
                close()
                moveToRelative(134f, -68f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, -8.49f, -3.51f)
                lineTo(120f, 101f)
                lineToRelative(-15f, 15f)
                lineToRelative(31.52f, 31.51f)
                arcTo(12f, 12f, 0f, false, true, 140f, 156f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(161f)
                lineTo(79.51f, 124.49f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineTo(157f, 104f)
                horizontalLineToRelative(31f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
            }
        }.build()
        return _PersonSimpleBike!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleBike: ImageVector? = null
