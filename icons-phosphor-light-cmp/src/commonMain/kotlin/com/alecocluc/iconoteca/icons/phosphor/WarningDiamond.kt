package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WarningDiamond: ImageVector
    get() {
        if (_WarningDiamond != null) {
            return _WarningDiamond!!
        }
        _WarningDiamond = ImageVector.Builder(
            name = "WarningDiamond",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122f, 136f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(6f, 26f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 128f, 162f)
                close()
                moveToRelative(110f, -34f)
                arcToRelative(13.82f, 13.82f, 0f, false, true, -4.09f, 9.86f)
                lineToRelative(-96f, 96.06f)
                arcToRelative(14f, 14f, 0f, false, true, -19.72f, 0f)
                horizontalLineToRelative(0f)
                lineToRelative(-96f, -96.06f)
                arcToRelative(13.93f, 13.93f, 0f, false, true, 0f, -19.72f)
                lineToRelative(96.05f, -96.06f)
                arcToRelative(14f, 14f, 0f, false, true, 19.72f, 0f)
                lineToRelative(96f, 96.06f)
                arcTo(13.82f, 13.82f, 0f, false, true, 238f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(1.94f, 1.94f, 0f, false, false, -0.57f, -1.38f)
                lineTo(129.38f, 30.56f)
                arcToRelative(2f, 2f, 0f, false, false, -2.76f, 0f)
                lineTo(30.57f, 126.62f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.76f)
                lineToRelative(96.05f, 96.06f)
                horizontalLineToRelative(0f)
                arcToRelative(2f, 2f, 0f, false, false, 2.76f, 0f)
                lineToRelative(96.05f, -96.06f)
                arcTo(1.94f, 1.94f, 0f, false, false, 226f, 128f)
                close()
            }
        }.build()
        return _WarningDiamond!!
    }

@Suppress("ObjectPropertyName")
private var _WarningDiamond: ImageVector? = null
