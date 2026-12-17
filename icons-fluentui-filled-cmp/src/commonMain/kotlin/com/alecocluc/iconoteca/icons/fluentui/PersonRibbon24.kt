package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonRibbon24: ImageVector
    get() {
        if (_PersonRibbon24 != null) {
            return _PersonRibbon24!!
        }
        _PersonRibbon24 = ImageVector.Builder(
            name = "PersonRibbon24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 15.5f)
                curveToRelative(0f, -0.52f, 0.09f, -1.03f, 0.26f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(5f, 14f, 4f, 15.01f, 4f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.58f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveToRelative(1.55f, 2.17f, 4.07f, 3.24f, 7.49f, 3.24f)
                curveToRelative(1.51f, 0f, 2.85f, -0.21f, 4f, -0.63f)
                verticalLineToRelative(-3.05f)
                curveToRelative(-0.63f, -0.77f, -1f, -1.75f, -1f, -2.83f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(11f, 13.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(-1f, 3.75f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, -5f, 0f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.2f, 0.23f, 0.32f, 0.4f, 0.21f)
                lineToRelative(2.1f, -1.45f)
                lineToRelative(2.1f, 1.45f)
                curveToRelative(0.17f, 0.11f, 0.4f, 0f, 0.4f, -0.2f)
                verticalLineToRelative(-3.51f)
                close()
            }
        }.build()
        return _PersonRibbon24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonRibbon24: ImageVector? = null
