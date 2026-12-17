package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PawPrint: ImageVector
    get() {
        if (_PawPrint != null) {
            return _PawPrint!!
        }
        _PawPrint = ImageVector.Builder(
            name = "PawPrint",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 108f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 236f, 108f)
                close()
                moveTo(68f, 108f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 68f, 108f)
                close()
                moveTo(92f, 84f)
                arcTo(24f, 24f, 0f, true, false, 68f, 60f)
                arcTo(24f, 24f, 0f, false, false, 92f, 84f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, -24f)
                arcTo(24f, 24f, 0f, false, false, 164f, 84f)
                close()
                moveToRelative(48f, 100f)
                arcToRelative(44f, 44f, 0f, false, true, -61.1f, 40.55f)
                arcToRelative(60.15f, 60.15f, 0f, false, false, -45.8f, 0f)
                arcTo(44f, 44f, 0f, false, true, 67f, 145.34f)
                arcTo(31.33f, 31.33f, 0f, false, false, 81.91f, 126.6f)
                arcToRelative(48f, 48f, 0f, false, true, 92.18f, 0f)
                arcTo(31.34f, 31.34f, 0f, false, false, 189f, 145.34f)
                arcTo(44f, 44f, 0f, false, true, 212f, 184f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, -10.49f, -17.6f)
                lineToRelative(-0.1f, -0.06f)
                arcToRelative(55.22f, 55.22f, 0f, false, true, -26.37f, -33f)
                arcToRelative(24f, 24f, 0f, false, false, -46.08f, 0f)
                arcToRelative(55.21f, 55.21f, 0f, false, true, -26.37f, 33.05f)
                lineToRelative(-0.1f, 0.06f)
                arcTo(20f, 20f, 0f, false, false, 88f, 204f)
                arcToRelative(19.77f, 19.77f, 0f, false, false, 7.8f, -1.58f)
                lineToRelative(0.13f, 0f)
                arcToRelative(84f, 84f, 0f, false, true, 64.14f, 0f)
                lineToRelative(0.13f, 0f)
                arcTo(19.77f, 19.77f, 0f, false, false, 168f, 204f)
                arcTo(20f, 20f, 0f, false, false, 188f, 184f)
                close()
            }
        }.build()
        return _PawPrint!!
    }

@Suppress("ObjectPropertyName")
private var _PawPrint: ImageVector? = null
