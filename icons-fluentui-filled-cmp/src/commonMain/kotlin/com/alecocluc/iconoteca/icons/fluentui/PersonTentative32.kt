package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonTentative32: ImageVector
    get() {
        if (_PersonTentative32 != null) {
            return _PersonTentative32!!
        }
        _PersonTentative32 = ImageVector.Builder(
            name = "PersonTentative32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 9f)
                arcTo(7f, 7f, 0f, true, true, 9f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveTo(4f, 21.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 18f)
                horizontalLineToRelative(8.88f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, 0.85f, 11.96f)
                curveToRelative(-0.4f, 0.03f, -0.81f, 0.04f, -1.23f, 0.04f)
                curveToRelative(-3.2f, 0f, -6.14f, -0.82f, -8.32f, -2.2f)
                curveTo(5.52f, 26.41f, 4f, 24.4f, 4f, 22f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(13.54f, 6.55f)
                arcToRelative(7.48f, 7.48f, 0f, false, true, -1.12f, -2.06f)
                lineTo(26f, 16.42f)
                curveToRelative(0.75f, 0.27f, 1.44f, 0.64f, 2.06f, 1.12f)
                lineToRelative(-10.51f, 10.5f)
                close()
                moveTo(23.5f, 16f)
                horizontalLineToRelative(0.09f)
                lineTo(16f, 23.59f)
                verticalLineTo(23.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, -7.5f)
                close()
                moveToRelative(-4.55f, 13.46f)
                lineToRelative(10.51f, -10.5f)
                curveToRelative(0.48f, 0.6f, 0.85f, 1.3f, 1.12f, 2.05f)
                lineTo(21f, 30.58f)
                arcToRelative(7.48f, 7.48f, 0f, false, true, -2.06f, -1.12f)
                close()
                moveTo(23.41f, 31f)
                lineTo(31f, 23.41f)
                verticalLineToRelative(0.09f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -7.59f, 7.5f)
                close()
            }
        }.build()
        return _PersonTentative32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTentative32: ImageVector? = null
