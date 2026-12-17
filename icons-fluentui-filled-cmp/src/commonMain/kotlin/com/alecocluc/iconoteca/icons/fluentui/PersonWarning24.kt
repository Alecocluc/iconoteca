package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonWarning24: ImageVector
    get() {
        if (_PersonWarning24 != null) {
            return _PersonWarning24!!
        }
        _PersonWarning24 = ImageVector.Builder(
            name = "PersonWarning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.27f, 20.38f)
                lineTo(14.46f, 14f)
                horizontalLineToRelative(-8.2f)
                curveTo(5f, 14f, 4f, 15f, 4f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveToRelative(1.4f, 1.95f, 3.6f, 3.02f, 6.54f, 3.2f)
                curveToRelative(-0.1f, -0.51f, -0.04f, -1.06f, 0.22f, -1.59f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(4.16f, 10.83f)
                lineToRelative(-4f, 8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.51f, 23f)
                horizontalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.33f, -2.17f)
                lineToRelative(-4f, -8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.68f, 0f)
                close()
                moveTo(18f, 15.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _PersonWarning24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWarning24: ImageVector? = null
