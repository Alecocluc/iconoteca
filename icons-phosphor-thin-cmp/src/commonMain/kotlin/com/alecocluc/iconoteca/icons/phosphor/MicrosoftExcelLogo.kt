package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MicrosoftExcelLogo: ImageVector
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
                moveTo(200f, 28f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 40f)
                verticalLineTo(68f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(60f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 200f, 28f)
                close()
                moveToRelative(-44f, 72f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(56f)
                horizontalLineTo(156f)
                close()
                moveToRelative(48f, -60f)
                verticalLineTo(92f)
                horizontalLineTo(156f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineToRelative(-4f)
                verticalLineTo(36f)
                horizontalLineToRelative(60f)
                arcTo(4f, 4f, 0f, false, true, 204f, 40f)
                close()
                moveTo(68f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(60f)
                verticalLineTo(68f)
                horizontalLineTo(68f)
                close()
                moveTo(36f, 176f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 176f)
                close()
                moveToRelative(32f, 40f)
                verticalLineTo(188f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(32f)
                horizontalLineTo(72f)
                arcTo(4f, 4f, 0f, false, true, 68f, 216f)
                close()
                moveToRelative(132f, 4f)
                horizontalLineTo(140f)
                verticalLineTo(188f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(164f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(52f)
                arcTo(4f, 4f, 0f, false, true, 200f, 220f)
                close()
                moveTo(68.93f, 149.44f)
                lineTo(86.79f, 128f)
                lineTo(68.93f, 106.56f)
                arcToRelative(4f, 4f, 0f, false, true, 6.14f, -5.12f)
                lineTo(92f, 121.75f)
                lineToRelative(16.93f, -20.31f)
                arcToRelative(4f, 4f, 0f, true, true, 6.14f, 5.12f)
                lineTo(97.21f, 128f)
                lineToRelative(17.86f, 21.44f)
                arcToRelative(4f, 4f, 0f, true, true, -6.14f, 5.12f)
                lineTo(92f, 134.25f)
                lineTo(75.07f, 154.56f)
                arcTo(4f, 4f, 0f, false, true, 72f, 156f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -2.56f, -0.93f)
                arcTo(4f, 4f, 0f, false, true, 68.93f, 149.44f)
                close()
            }
        }.build()
        return _MicrosoftExcelLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftExcelLogo: ImageVector? = null
