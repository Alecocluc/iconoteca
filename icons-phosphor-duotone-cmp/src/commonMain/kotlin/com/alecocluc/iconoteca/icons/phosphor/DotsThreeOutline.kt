package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DotsThreeOutline: ImageVector
    get() {
        if (_DotsThreeOutline != null) {
            return _DotsThreeOutline!!
        }
        _DotsThreeOutline = ImageVector.Builder(
            name = "DotsThreeOutline",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 128f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 152f, 128f)
                close()
                moveTo(48f, 104f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 48f, 104f)
                close()
                moveToRelative(160f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 208f, 104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 128f, 96f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 144f)
                close()
                moveTo(48f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 48f, 96f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 48f, 144f)
                close()
                moveTo(208f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 208f, 96f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 208f, 144f)
                close()
            }
        }.build()
        return _DotsThreeOutline!!
    }

@Suppress("ObjectPropertyName")
private var _DotsThreeOutline: ImageVector? = null
