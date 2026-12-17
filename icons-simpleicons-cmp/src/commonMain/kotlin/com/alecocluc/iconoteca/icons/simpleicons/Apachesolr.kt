package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Apachesolr: ImageVector
    get() {
        if (_Apachesolr != null) {
            return _Apachesolr!!
        }
        _Apachesolr = ImageVector.Builder(
            name = "Apachesolr",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.741f, 3.8f)
                lineTo(8.926f, 16.573f)
                lineToRelative(14.849f, -6.851f)
                arcTo(11.979f, 11.979f, 0f, false, false, 20.741f, 3.8f)
                moveTo(11.975f, 0f)
                curveToRelative(-1.637f, 0f, -3.197f, 0.328f, -4.619f, 0.921f)
                lineToRelative(-1.585f, 13.36f)
                lineTo(13.693f, 0.124f)
                arcTo(12.168f, 12.168f, 0f, false, false, 11.975f, 0f)
                moveToRelative(11.918f, 10.459f)
                lineToRelative(-14.07f, 7.874f)
                lineToRelative(13.201f, -1.566f)
                arcToRelative(11.976f, 11.976f, 0f, false, false, 0.869f, -6.308f)
                moveToRelative(-5.188f, 11.527f)
                arcToRelative(12.084f, 12.084f, 0f, false, false, 3.8f, -4.16f)
                lineToRelative(-12.374f, 2.457f)
                lineToRelative(8.574f, 1.703f)
                close()
                moveTo(14.417f, 0.249f)
                lineTo(7.53f, 15.177f)
                lineTo(20.306f, 3.36f)
                arcTo(11.978f, 11.978f, 0f, false, false, 14.417f, 0.249f)
                moveTo(12.98f, 24f)
                arcToRelative(11.938f, 11.938f, 0f, false, false, 3.774f, -0.945f)
                lineToRelative(-6.931f, -0.822f)
                lineTo(12.98f, 24f)
                close()
                moveTo(1.016f, 7.08f)
                arcToRelative(11.944f, 11.944f, 0f, false, false, -1.013f, 3.864f)
                lineToRelative(1.867f, 3.337f)
                lineToRelative(-0.854f, -7.201f)
                close()
                moveToRelative(5.298f, -5.665f)
                arcToRelative(12.076f, 12.076f, 0f, false, false, -4.236f, 3.784f)
                lineToRelative(1.743f, 8.773f)
                lineTo(6.314f, 1.415f)
                close()
            }
        }.build()
        return _Apachesolr!!
    }

@Suppress("ObjectPropertyName")
private var _Apachesolr: ImageVector? = null
