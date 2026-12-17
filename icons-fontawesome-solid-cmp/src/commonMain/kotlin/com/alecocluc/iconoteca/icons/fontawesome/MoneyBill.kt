package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MoneyBill: ImageVector
    get() {
        if (_MoneyBill != null) {
            return _MoneyBill!!
        }
        _MoneyBill = ImageVector.Builder(
            name = "MoneyBill",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                curveTo(28.7f, 64f, 0f, 92.7f, 0f, 128f)
                lineTo(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 64f)
                close()
                moveToRelative(192f, 96f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, 192f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, -192f)
                close()
                moveToRelative(192f, 24f)
                curveToRelative(0f, 4.4f, -3.6f, 8.1f, -8f, 7.5f)
                curveToRelative(-29f, -3.6f, -51.9f, -26.6f, -55.5f, -55.5f)
                curveToRelative(-0.5f, -4.4f, 3.1f, -8f, 7.5f, -8f)
                lineToRelative(48f, 0f)
                curveToRelative(4.4f, 0f, 8f, 3.6f, 8f, 8f)
                lineToRelative(0f, 48f)
                close()
                moveTo(64f, 328f)
                curveToRelative(0f, -4.4f, 3.6f, -8.1f, 8f, -7.5f)
                curveToRelative(29f, 3.6f, 51.9f, 26.6f, 55.5f, 55.5f)
                curveToRelative(0.5f, 4.4f, -3.1f, 8f, -7.5f, 8f)
                lineToRelative(-48f, 0f)
                curveToRelative(-4.4f, 0f, -8f, -3.6f, -8f, -8f)
                lineToRelative(0f, -48f)
                close()
                moveToRelative(8f, -136.5f)
                curveToRelative(-4.4f, 0.5f, -8f, -3.1f, -8f, -7.5f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -4.4f, 3.6f, -8f, 8f, -8f)
                lineToRelative(48f, 0f)
                curveToRelative(4.4f, 0f, 8.1f, 3.6f, 7.5f, 8f)
                curveToRelative(-3.6f, 29f, -26.6f, 51.9f, -55.5f, 55.5f)
                close()
                moveToRelative(368f, 129f)
                curveToRelative(4.4f, -0.5f, 8f, 3.1f, 8f, 7.5f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 4.4f, -3.6f, 8f, -8f, 8f)
                lineToRelative(-48f, 0f)
                curveToRelative(-4.4f, 0f, -8.1f, -3.6f, -7.5f, -8f)
                curveToRelative(3.6f, -29f, 26.6f, -51.9f, 55.5f, -55.5f)
                close()
            }
        }.build()
        return _MoneyBill!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyBill: ImageVector? = null
