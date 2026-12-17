package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentFolder32: ImageVector
    get() {
        if (_DocumentFolder32 != null) {
            return _DocumentFolder32!!
        }
        _DocumentFolder32 = ImageVector.Builder(
            name = "DocumentFolder32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5f, 5.25f)
                verticalLineToRelative(4.42f)
                curveToRelative(0.4f, -0.11f, 0.82f, -0.17f, 1.25f, -0.17f)
                horizontalLineToRelative(4.82f)
                curveToRelative(1.26f, 0f, 2.47f, 0.5f, 3.36f, 1.4f)
                lineToRelative(6.6f, 6.6f)
                horizontalLineToRelative(2.47f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-12f)
                close()
                moveTo(27f, 17.67f)
                curveToRelative(-0.4f, -0.11f, -0.82f, -0.17f, -1.25f, -0.17f)
                horizontalLineTo(25f)
                verticalLineTo(5.75f)
                curveToRelative(1.17f, 0.49f, 2f, 1.65f, 2f, 3f)
                verticalLineToRelative(8.92f)
                close()
                moveTo(3f, 14.25f)
                curveTo(3f, 12.45f, 4.46f, 11f, 6.25f, 11f)
                horizontalLineToRelative(4.82f)
                curveToRelative(0.86f, 0f, 1.69f, 0.34f, 2.3f, 0.95f)
                lineToRelative(6.68f, 6.68f)
                curveToRelative(0.23f, 0.24f, 0.55f, 0.37f, 0.88f, 0.37f)
                horizontalLineToRelative(4.82f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(3.25f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 25.5f)
                verticalLineTo(14.25f)
                close()
            }
        }.build()
        return _DocumentFolder32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder32: ImageVector? = null
