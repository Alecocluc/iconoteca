package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonVoice32: ImageVector
    get() {
        if (_PersonVoice32 != null) {
            return _PersonVoice32!!
        }
        _PersonVoice32 = ImageVector.Builder(
            name = "PersonVoice32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.5f, 18f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, -1.52f, 4.42f, -3.68f, 5.8f)
                arcTo(15.68f, 15.68f, 0f, false, true, 14f, 30f)
                curveToRelative(-3.2f, 0f, -6.14f, -0.82f, -8.32f, -2.2f)
                curveTo(3.52f, 26.41f, 2f, 24.4f, 2f, 22f)
                verticalLineToRelative(-0.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5.5f, 18f)
                horizontalLineToRelative(17f)
                close()
                moveToRelative(-17f, 2f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.47f, 0.94f, 2.95f, 2.76f, 4.1f)
                curveTo(8.56f, 27.27f, 11.12f, 28f, 14f, 28f)
                reflectiveCurveToRelative(5.43f, -0.74f, 7.24f, -1.9f)
                curveTo(23.06f, 24.96f, 24f, 23.48f, 24f, 22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(14f, 2f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -14f)
                close()
                moveToRelative(13.35f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, 0.5f)
                arcToRelative(15.95f, 15.95f, 0f, false, true, 0f, 12.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.83f, -0.8f)
                arcToRelative(13.95f, 13.95f, 0f, false, false, 0f, -11.2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.51f, -1.3f)
                close()
                moveTo(14f, 4f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
                moveToRelative(10.14f, 0.61f)
                arcToRelative(1f, 1f, 0f, false, true, 1.26f, 0.64f)
                arcToRelative(11.99f, 11.99f, 0f, false, true, 0f, 7.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.9f, -0.63f)
                arcToRelative(9.99f, 9.99f, 0f, false, false, 0f, -6.25f)
                arcToRelative(1f, 1f, 0f, false, true, 0.64f, -1.26f)
                close()
            }
        }.build()
        return _PersonVoice32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonVoice32: ImageVector? = null
