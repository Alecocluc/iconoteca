package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MicrosoftPowerpointLogo: ImageVector
    get() {
        if (_MicrosoftPowerpointLogo != null) {
            return _MicrosoftPowerpointLogo!!
        }
        _MicrosoftPowerpointLogo = ImageVector.Builder(
            name = "MicrosoftPowerpointLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 98f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(142f)
                horizontalLineTo(96f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, -44f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(86f)
                verticalLineTo(110f)
                horizontalLineTo(96f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, 20f)
                close()
                moveTo(136f, 26f)
                arcTo(102.35f, 102.35f, 0f, false, false, 55f, 66f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(55f)
                arcTo(102f, 102f, 0f, true, false, 136f, 26f)
                close()
                moveToRelative(89.8f, 96f)
                horizontalLineTo(158f)
                verticalLineTo(80f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineToRelative(-2f)
                verticalLineTo(38.2f)
                arcTo(90.15f, 90.15f, 0f, false, true, 225.8f, 122f)
                close()
                moveTo(130f, 38.21f)
                verticalLineTo(66f)
                horizontalLineTo(70.78f)
                arcTo(90.39f, 90.39f, 0f, false, true, 130f, 38.21f)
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
                moveToRelative(32.78f, 14f)
                horizontalLineTo(130f)
                verticalLineToRelative(27.79f)
                arcTo(90.39f, 90.39f, 0f, false, true, 70.78f, 190f)
                close()
                moveTo(142f, 217.8f)
                verticalLineTo(190f)
                horizontalLineToRelative(2f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(134f)
                horizontalLineToRelative(67.8f)
                arcTo(90.14f, 90.14f, 0f, false, true, 142f, 217.8f)
                close()
            }
        }.build()
        return _MicrosoftPowerpointLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftPowerpointLogo: ImageVector? = null
