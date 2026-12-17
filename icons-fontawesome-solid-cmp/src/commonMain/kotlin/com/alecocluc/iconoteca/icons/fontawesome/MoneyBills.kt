package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MoneyBills: ImageVector
    get() {
        if (_MoneyBills != null) {
            return _MoneyBills!!
        }
        _MoneyBills = ImageVector.Builder(
            name = "MoneyBills",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 32f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(352f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(160f, 32f)
                close()
                moveToRelative(176f, 96f)
                arcToRelative(80f, 80f, 0f, true, true, 0f, 160f)
                arcToRelative(80f, 80f, 0f, true, true, 0f, -160f)
                close()
                moveTo(160f, 152f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -4.4f, 3.6f, -8f, 8f, -8f)
                lineToRelative(48f, 0f)
                curveToRelative(4.4f, 0f, 8.1f, 3.6f, 7.5f, 8f)
                curveToRelative(-3.6f, 29f, -26.6f, 51.9f, -55.5f, 55.5f)
                curveToRelative(-4.4f, 0.5f, -8f, -3.1f, -8f, -7.5f)
                close()
                moveToRelative(0f, 112f)
                curveToRelative(0f, -4.4f, 3.6f, -8.1f, 8f, -7.5f)
                curveToRelative(29f, 3.6f, 51.9f, 26.6f, 55.5f, 55.5f)
                curveToRelative(0.5f, 4.4f, -3.1f, 8f, -7.5f, 8f)
                lineToRelative(-48f, 0f)
                curveToRelative(-4.4f, 0f, -8f, -3.6f, -8f, -8f)
                lineToRelative(0f, -48f)
                close()
                moveTo(504f, 159.5f)
                curveToRelative(-29f, -3.6f, -51.9f, -26.6f, -55.5f, -55.5f)
                curveToRelative(-0.5f, -4.4f, 3.1f, -8f, 7.5f, -8f)
                lineToRelative(48f, 0f)
                curveToRelative(4.4f, 0f, 8f, 3.6f, 8f, 8f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 4.4f, -3.6f, 8.1f, -8f, 7.5f)
                close()
                moveTo(512f, 264f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 4.4f, -3.6f, 8f, -8f, 8f)
                lineToRelative(-48f, 0f)
                curveToRelative(-4.4f, 0f, -8.1f, -3.6f, -7.5f, -8f)
                curveToRelative(3.6f, -29f, 26.6f, -51.9f, 55.5f, -55.5f)
                curveToRelative(4.4f, -0.5f, 8f, 3.1f, 8f, 7.5f)
                close()
                moveTo(48f, 152f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveTo(0f, 138.7f, 0f, 152f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(392f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(64f, 432f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -264f)
                close()
            }
        }.build()
        return _MoneyBills!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyBills: ImageVector? = null
