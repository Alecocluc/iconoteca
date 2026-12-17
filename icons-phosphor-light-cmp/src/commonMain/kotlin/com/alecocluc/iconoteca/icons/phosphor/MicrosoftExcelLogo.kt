package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MicrosoftExcelLogo: ImageVector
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
                moveTo(200f, 26f)
                horizontalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 58f, 40f)
                verticalLineTo(66f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(58f)
                verticalLineToRelative(26f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 200f, 26f)
                close()
                moveToRelative(-42f, 76f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(52f)
                horizontalLineTo(158f)
                close()
                moveToRelative(44f, -62f)
                verticalLineTo(90f)
                horizontalLineTo(158f)
                verticalLineTo(80f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineToRelative(-2f)
                verticalLineTo(38f)
                horizontalLineToRelative(58f)
                arcTo(2f, 2f, 0f, false, true, 202f, 40f)
                close()
                moveTo(70f, 40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(58f)
                verticalLineTo(66f)
                horizontalLineTo(70f)
                close()
                moveTo(38f, 176f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(144f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 38f, 176f)
                close()
                moveToRelative(32f, 40f)
                verticalLineTo(190f)
                horizontalLineToRelative(60f)
                verticalLineToRelative(28f)
                horizontalLineTo(72f)
                arcTo(2f, 2f, 0f, false, true, 70f, 216f)
                close()
                moveToRelative(130f, 2f)
                horizontalLineTo(142f)
                verticalLineTo(190f)
                horizontalLineToRelative(2f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(166f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(50f)
                arcTo(2f, 2f, 0f, false, true, 200f, 218f)
                close()
                moveTo(67.39f, 148.16f)
                lineTo(84.19f, 128f)
                lineToRelative(-16.8f, -20.16f)
                arcToRelative(6f, 6f, 0f, true, true, 9.22f, -7.68f)
                lineTo(92f, 118.63f)
                lineToRelative(15.39f, -18.47f)
                arcToRelative(6f, 6f, 0f, false, true, 9.22f, 7.68f)
                lineTo(99.81f, 128f)
                lineToRelative(16.8f, 20.16f)
                arcToRelative(6f, 6f, 0f, true, true, -9.22f, 7.68f)
                lineTo(92f, 137.37f)
                lineTo(76.61f, 155.84f)
                arcToRelative(6f, 6f, 0f, false, true, -9.22f, -7.68f)
                close()
            }
        }.build()
        return _MicrosoftExcelLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftExcelLogo: ImageVector? = null
