package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MultiselectLtr20: ImageVector
    get() {
        if (_MultiselectLtr20 != null) {
            return _MultiselectLtr20!!
        }
        _MultiselectLtr20 = ImageVector.Builder(
            name = "MultiselectLtr20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3.2f)
                curveToRelative(0.31f, 0.27f, 0.33f, 0.74f, 0.06f, 1.05f)
                lineToRelative(-2.25f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.09f, 0.03f)
                lineTo(1.72f, 5.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(0.7f, 0.7f)
                lineToRelative(1.71f, -1.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.06f)
                close()
                moveTo(8f, 5.24f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 5.25f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(-2.44f, -0.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.12f, -1f)
                lineToRelative(-1.72f, 1.91f)
                lineToRelative(-0.69f, -0.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(1.25f, 1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.09f, -0.03f)
                lineToRelative(2.25f, -2.5f)
                close()
            }
        }.build()
        return _MultiselectLtr20!!
    }

@Suppress("ObjectPropertyName")
private var _MultiselectLtr20: ImageVector? = null
