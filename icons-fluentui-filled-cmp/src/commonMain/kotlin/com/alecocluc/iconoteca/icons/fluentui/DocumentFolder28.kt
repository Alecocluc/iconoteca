package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentFolder28: ImageVector
    get() {
        if (_DocumentFolder28 != null) {
            return _DocumentFolder28!!
        }
        _DocumentFolder28 = ImageVector.Builder(
            name = "DocumentFolder28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4f, 4.75f)
                verticalLineToRelative(4.68f)
                arcTo(3.73f, 3.73f, 0f, false, true, 5.75f, 9f)
                horizontalLineToRelative(3.92f)
                curveToRelative(1f, 0f, 1.95f, 0.4f, 2.65f, 1.1f)
                lineToRelative(5.83f, 5.83f)
                curveToRelative(0.05f, 0.04f, 0.11f, 0.07f, 0.18f, 0.07f)
                horizontalLineToRelative(2.17f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17.75f, 2f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(23f, 16.07f)
                curveToRelative(-0.24f, -0.04f, -0.5f, -0.07f, -0.75f, -0.07f)
                horizontalLineToRelative(-0.75f)
                verticalLineTo(4.8f)
                curveToRelative(0.89f, 0.46f, 1.5f, 1.38f, 1.5f, 2.45f)
                verticalLineToRelative(8.82f)
                close()
                moveTo(3f, 12.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 10f)
                horizontalLineToRelative(3.92f)
                curveToRelative(0.73f, 0f, 1.43f, 0.29f, 1.95f, 0.8f)
                lineToRelative(5.82f, 5.83f)
                curveToRelative(0.24f, 0.24f, 0.56f, 0.37f, 0.89f, 0.37f)
                horizontalLineToRelative(3.92f)
                arcTo(2.75f, 2.75f, 0f, false, true, 25f, 19.75f)
                verticalLineToRelative(2.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 26f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 22.25f)
                verticalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _DocumentFolder28!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder28: ImageVector? = null
