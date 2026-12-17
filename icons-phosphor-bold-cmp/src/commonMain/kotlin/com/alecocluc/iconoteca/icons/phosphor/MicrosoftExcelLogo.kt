package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MicrosoftExcelLogo: ImageVector
    get() {
        if (_MicrosoftExcelLogo != null) {
            return _MicrosoftExcelLogo!!
        }
        _MicrosoftExcelLogo = ImageVector.Builder(
            name = "MicrosoftExcelLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 20f)
                horizontalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 52f, 40f)
                verticalLineTo(56f)
                horizontalLineTo(36f)
                arcTo(20f, 20f, 0f, false, false, 16f, 76f)
                verticalLineTo(180f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(52f)
                verticalLineToRelative(16f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 200f, 20f)
                close()
                moveToRelative(-32f, 88f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(40f)
                horizontalLineTo(168f)
                close()
                moveToRelative(28f, -24f)
                horizontalLineTo(168f)
                verticalLineTo(76f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                verticalLineTo(44f)
                horizontalLineToRelative(48f)
                close()
                moveTo(76f, 44f)
                horizontalLineToRelative(48f)
                verticalLineTo(56f)
                horizontalLineTo(76f)
                close()
                moveTo(40f, 80f)
                horizontalLineTo(144f)
                verticalLineToRelative(96f)
                horizontalLineTo(40f)
                close()
                moveTo(76f, 200f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(12f)
                horizontalLineTo(76f)
                close()
                moveToRelative(72f, 12f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(40f)
                close()
                moveTo(64.32f, 161.22f)
                arcToRelative(12f, 12f, 0f, false, true, -1.54f, -16.9f)
                lineTo(76.38f, 128f)
                lineToRelative(-13.6f, -16.32f)
                arcTo(12f, 12f, 0f, true, true, 81.22f, 96.32f)
                lineTo(92f, 109.25f)
                lineToRelative(10.78f, -12.93f)
                arcToRelative(12f, 12f, 0f, false, true, 18.44f, 15.36f)
                lineTo(107.62f, 128f)
                lineToRelative(13.6f, 16.32f)
                arcToRelative(12f, 12f, 0f, true, true, -18.44f, 15.36f)
                lineTo(92f, 146.75f)
                lineTo(81.22f, 159.68f)
                arcToRelative(12f, 12f, 0f, false, true, -16.9f, 1.54f)
                close()
            }
        }.build()
        return _MicrosoftExcelLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftExcelLogo: ImageVector? = null
