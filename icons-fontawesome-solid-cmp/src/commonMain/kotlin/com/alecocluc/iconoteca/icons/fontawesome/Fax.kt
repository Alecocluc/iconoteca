package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Fax: ImageVector
    get() {
        if (_Fax != null) {
            return _Fax!!
        }
        _Fax = ImageVector.Builder(
            name = "Fax",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 64f)
                lineToRelative(0f, 80f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -80f)
                lineToRelative(146.7f, 0f)
                lineToRelative(45.3f, 45.3f)
                lineToRelative(0f, 34.7f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -34.7f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(416f, 18.7f)
                curveTo(404f, 6.7f, 387.7f, 0f, 370.7f, 0f)
                lineTo(224f, 0f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                close()
                moveTo(32f, 128f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineTo(0f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(48f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -288f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-48f, 0f)
                close()
                moveToRelative(448f, 64f)
                lineToRelative(-320f, 0f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
                moveTo(224f, 288f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveTo(336f, 264f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
                moveTo(312f, 384f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveTo(424f, 264f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
                moveTo(400f, 384f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
            }
        }.build()
        return _Fax!!
    }

@Suppress("ObjectPropertyName")
private var _Fax: ImageVector? = null
