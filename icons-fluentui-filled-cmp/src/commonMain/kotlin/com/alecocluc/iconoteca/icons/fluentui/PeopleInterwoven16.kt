package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleInterwoven16: ImageVector
    get() {
        if (_PeopleInterwoven16 != null) {
            return _PeopleInterwoven16!!
        }
        _PeopleInterwoven16 = ImageVector.Builder(
            name = "PeopleInterwoven16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.4f, 7.8f)
                curveToRelative(1.51f, 0f, 2.46f, 1.34f, 3.64f, 1.82f)
                curveToRelative(0.16f, 0.07f, 0.24f, 0.27f, 0.14f, 0.42f)
                lineToRelative(-2.81f, 4.05f)
                curveToRelative(-0.44f, 0.63f, -1.35f, 0.66f, -1.84f, 0.07f)
                lineToRelative(-2.36f, -2.88f)
                arcToRelative(0.48f, 0.48f, 0f, false, true, -0.05f, -0.54f)
                curveTo(1.79f, 9.54f, 3.07f, 7.8f, 4.4f, 7.8f)
                close()
                moveToRelative(6.2f, 0.48f)
                arcToRelative(1.15f, 1.15f, 0f, false, true, 1.83f, -0.07f)
                lineToRelative(2.36f, 2.88f)
                curveToRelative(0.13f, 0.16f, 0.15f, 0.37f, 0.06f, 0.54f)
                curveToRelative(-0.67f, 1.2f, -1.96f, 2.95f, -3.29f, 2.95f)
                curveToRelative(-1.5f, 0f, -2.46f, -1.35f, -3.64f, -1.83f)
                curveToRelative(-0.16f, -0.06f, -0.24f, -0.27f, -0.13f, -0.41f)
                lineToRelative(2.8f, -4.06f)
                close()
                moveTo(5f, 2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
        }.build()
        return _PeopleInterwoven16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleInterwoven16: ImageVector? = null
